package com.ccx58.hrsys_ssm.entity;

public class Performance {
    private Integer id;
    private Integer empId;
    private String cycleType;   // 考核周期：月度/季度/年度
    private String cycle;        // 周期：2026-11 / 2026-Q4 / 2026
    private Integer score;       // KPI 得分 0-100
    private String grade;       // 评级 S/A/B/C
    private String comment;      // 评语
    private String assessor;      // 考核人
    private Employee emp;
    private String empName;

    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    public Integer getEmpId() {return empId;}
    public void setEmpId(Integer empId) {this.empId = empId;}
    public String getCycleType() {return cycleType;}
    public void setCycleType(String cycleType) {this.cycleType = cycleType;}
    public String getCycle() {return cycle;}
    public void setCycle(String cycle) {this.cycle = cycle;}
    public Integer getScore() {return score;}
    public void setScore(Integer score) {this.score = score;}
    public String getGrade() {return grade;}
    public void setGrade(String grade) {this.grade = grade;}
    public String getComment() {return comment;}
    public void setComment(String comment) {this.comment = comment;}
    public String getAssessor() {return assessor;}
    public void setAssessor(String assessor) {this.assessor = assessor;}
    public Employee getEmp() {return emp;}
    public void setEmp(Employee emp) {this.emp = emp;}
    public String getEmpName() {return empName;}
    public void setEmpName(String empName) {this.empName = empName;}
}
