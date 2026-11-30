package com.ccx58.hrsys_ssm.service.impl;

import com.ccx58.hrsys_ssm.dao.AttendanceDao;
import com.ccx58.hrsys_ssm.dao.EmployeeDao;
import com.ccx58.hrsys_ssm.dao.PerformanceDao;
import com.ccx58.hrsys_ssm.dao.SalaryDao;
import com.ccx58.hrsys_ssm.dao.SysUserDao;
import com.ccx58.hrsys_ssm.dao.TrainingDao;
import com.ccx58.hrsys_ssm.entity.Attendance;
import com.ccx58.hrsys_ssm.entity.Employee;
import com.ccx58.hrsys_ssm.entity.Performance;
import com.ccx58.hrsys_ssm.entity.Salary;
import com.ccx58.hrsys_ssm.entity.SysUser;
import com.ccx58.hrsys_ssm.entity.Training;
import com.ccx58.hrsys_ssm.service.AiService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AiServiceImpl implements AiService {

    @Value("${ai.base-url:}")
    private String baseUrl;
    @Value("${ai.api-key:}")
    private String apiKey;
    @Value("${ai.model:}")
    private String model;

    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private SysUserDao sysUserDao;
    @Autowired
    private EmployeeDao employeeDao;
    @Autowired
    private SalaryDao salaryDao;
    @Autowired
    private PerformanceDao performanceDao;
    @Autowired
    private TrainingDao trainingDao;
    @Autowired
    private AttendanceDao attendanceDao;

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    private static final String ROLE_RULE =
            "你是人事管理系统（HR System）的智能助手，用简洁、友好的中文回答员工关于制度、考勤、薪酬、绩效、培训等方面的问题。"
            + "回答个人相关问题时，只能依据下方【当前员工档案】中的真实数据；档案里没有的数据，要如实说明“系统中暂无相关记录”，不要编造数字、评级或经历。";

    @Override
    public String chat(String account, String message, List<Map<String, String>> history) {
        if (message == null || message.trim().isEmpty()) {
            return "请输入你的问题。";
        }
        if (apiKey == null || apiKey.trim().isEmpty()) {
            return "AI 助手尚未配置密钥：请在后端 application.properties 的 ai.api-key 填入申请到的密钥后重启。";
        }
        try {
            String profile = buildProfile(account);

            ObjectNode body = objectMapper.createObjectNode();
            body.put("model", model);
            body.put("temperature", 0.7);
            body.put("stream", false);

            ArrayNode messages = body.putArray("messages");
            ObjectNode sys = messages.addObject();
            sys.put("role", "system");
            sys.put("content", ROLE_RULE + "\n【当前员工档案】\n" + profile);

            if (history != null) {
                for (Map<String, String> h : history) {
                    String role = h.get("role");
                    String content = h.get("content");
                    if (role != null && content != null && !content.isEmpty()) {
                        ObjectNode m = messages.addObject();
                        m.put("role", role);
                        m.put("content", content);
                    }
                }
            }
            ObjectNode user = messages.addObject();
            user.put("role", "user");
            user.put("content", message.trim());

            String url = baseUrl.endsWith("/") ? baseUrl + "chat/completions" : baseUrl + "/chat/completions";
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + apiKey.trim())
                    .timeout(Duration.ofSeconds(30))
                    .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(body)))
                    .build();

            HttpResponse<String> resp = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            JsonNode root = objectMapper.readTree(resp.body());
            JsonNode content = root.path("choices").path(0).path("message").path("content");
            if (content.isMissingNode() || content.asText().isEmpty()) {
                JsonNode err = root.path("error").path("message");
                return "模型返回异常：" + (err.isMissingNode() ? resp.body() : err.asText());
            }
            return content.asText().trim();
        } catch (Exception e) {
            return "调用 AI 服务失败：" + e.getMessage();
        }
    }

    /** 按登录账号汇总个人薪酬、绩效、培训、考勤档案，供模型结合回答。 */
    private String buildProfile(String account) {
        StringBuilder sb = new StringBuilder();
        if (account == null || account.trim().isEmpty()) {
            return "未识别到登录身份，暂无个人档案数据。";
        }
        SysUser user = sysUserDao.searchByUsername(account.trim());
        if (user == null) {
            return "未在系统中找到当前登录账号，暂无个人档案数据。";
        }

        Integer empId = user.getEmpId();
        Employee emp = empId == null ? null : employeeDao.searchById(empId);

        String name = user.getRealName() != null ? user.getRealName() : user.getEmpName();
        sb.append("姓名：").append(name == null || name.isEmpty() ? "—" : name).append("\n");
        sb.append("工号：").append(emp != null && emp.getNumber() != null ? emp.getNumber() : "—").append("\n");
        sb.append("部门：").append(user.getDeptName() != null ? user.getDeptName() : "—").append("\n");
        sb.append("在职状态：").append(emp != null && emp.getStatus() != null ? emp.getStatus() : "—").append("\n");
        if (emp != null && emp.getEntryDate() != null && !emp.getEntryDate().isEmpty()) {
            sb.append("入职日期：").append(emp.getEntryDate()).append("\n");
        }

        appendSalary(sb, empId);
        appendPerformance(sb, empId);
        appendTraining(sb, empId);
        appendAttendance(sb, empId);
        return sb.toString().trim();
    }

    private void appendSalary(StringBuilder sb, Integer empId) {
        sb.append("\n【薪酬】");
        if (empId == null) {
            sb.append("暂无工资记录。\n");
            return;
        }
        Salary cond = new Salary();
        cond.setEmpId(empId);
        List<Salary> list = salaryDao.search(cond);
        if (list == null || list.isEmpty()) {
            sb.append("暂无工资记录。\n");
            return;
        }
        sb.append("共 ").append(list.size()).append(" 期，最近记录（按月倒序，最多列 3 期）：\n");
        int limit = Math.min(3, list.size());
        for (int i = 0; i < limit; i++) {
            Salary s = list.get(i);
            sb.append("- ").append(s.getSalaryMonth())
              .append(" 应发 ").append(money(s.getGross()))
              .append(" 实发 ").append(money(s.getNet()))
              .append(" 绩效奖金 ").append(money(s.getPerfBonus()))
              .append(" 社保公积金 ").append(money(s.getSocial()))
              .append(" 个税 ").append(money(s.getTax())).append("\n");
        }
    }

    private void appendPerformance(StringBuilder sb, Integer empId) {
        sb.append("【绩效】");
        if (empId == null) {
            sb.append("暂无绩效记录。\n");
            return;
        }
        Performance cond = new Performance();
        cond.setEmpId(empId);
        List<Performance> list = performanceDao.search(cond);
        if (list == null || list.isEmpty()) {
            sb.append("暂无绩效记录。\n");
            return;
        }
        sb.append("共 ").append(list.size()).append(" 条，最近记录（最多列 3 条）：\n");
        int limit = Math.min(3, list.size());
        for (int i = 0; i < limit; i++) {
            Performance p = list.get(i);
            sb.append("- ").append(p.getCycleType() == null ? "" : p.getCycleType())
              .append(" ").append(p.getCycle() == null ? "" : p.getCycle())
              .append("：得分 ").append(p.getScore() == null ? "—" : p.getScore())
              .append("，评级 ").append(p.getGrade() == null ? "—" : p.getGrade())
              .append("，考核人 ").append(p.getAssessor() == null ? "—" : p.getAssessor())
              .append("；评语：").append(p.getComment() == null || p.getComment().isEmpty() ? "无" : p.getComment())
              .append("\n");
        }
    }

    private void appendTraining(StringBuilder sb, Integer empId) {
        sb.append("【培训】");
        if (empId == null) {
            sb.append("暂无培训记录。\n");
            return;
        }
        Training cond = new Training();
        cond.setEmpId(empId);
        List<Training> list = trainingDao.search(cond);
        if (list == null || list.isEmpty()) {
            sb.append("暂无培训记录。\n");
            return;
        }
        Map<String, Integer> statusCount = new LinkedHashMap<>();
        for (Training t : list) {
            String st = t.getStatus() == null ? "未知" : t.getStatus();
            statusCount.merge(st, 1, Integer::sum);
        }
        sb.append("共 ").append(list.size()).append(" 门；状态统计：")
          .append(statusCount.toString()).append("\n");
        for (Training t : list) {
            sb.append("- 《").append(t.getCourse() == null ? "—" : t.getCourse())
              .append("》 类型 ").append(t.getCategory() == null ? "—" : t.getCategory())
              .append("，状态 ").append(t.getStatus() == null ? "—" : t.getStatus())
              .append("，评分 ").append(t.getScore() == null ? "—" : t.getScore())
              .append("，证书 ").append(t.getCertificate() == null || t.getCertificate().isEmpty() ? "无" : t.getCertificate())
              .append("\n");
        }
    }

    private void appendAttendance(StringBuilder sb, Integer empId) {
        sb.append("【考勤】");
        if (empId == null) {
            sb.append("暂无考勤记录。\n");
            return;
        }
        Attendance cond = new Attendance();
        cond.setEmpId(empId);
        List<Attendance> list = attendanceDao.search(cond);
        if (list == null || list.isEmpty()) {
            sb.append("暂无考勤记录。\n");
            return;
        }
        Map<String, Integer> statusCount = new LinkedHashMap<>();
        for (Attendance a : list) {
            String st = a.getStatus() == null ? "未知" : a.getStatus();
            statusCount.merge(st, 1, Integer::sum);
        }
        sb.append("共 ").append(list.size()).append(" 条；状态统计：")
          .append(statusCount.toString()).append("\n最近记录（最多 5 条）：\n");
        int limit = Math.min(5, list.size());
        for (int i = 0; i < limit; i++) {
            Attendance a = list.get(i);
            sb.append("- ").append(a.getAttendDate() == null ? "—" : a.getAttendDate())
              .append(" 状态 ").append(a.getStatus() == null ? "—" : a.getStatus())
              .append(" 上班 ").append(a.getCheckIn() == null ? "—" : a.getCheckIn())
              .append(" 下班 ").append(a.getCheckOut() == null ? "—" : a.getCheckOut())
              .append("\n");
        }
    }

    private String money(Double v) {
        if (v == null) return "—";
        return String.format("%.2f", v);
    }
}
