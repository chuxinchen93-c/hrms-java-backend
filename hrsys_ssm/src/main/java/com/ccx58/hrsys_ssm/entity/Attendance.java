package com.ccx58.hrsys_ssm.entity;

public class Attendance {
    private Integer id;
    private Integer empId;        // 关联员工 id
    private String attendDate;    // 考勤日期 attend_date
    private String checkIn;       // 上班打卡 check_in
    private String checkOut;      // 下班打卡 check_out
    private String status;        // 考勤状态：正常/迟到/早退/缺勤/请假/加班
    private String remark;        // 备注
    private String approver;      // 审批人（补卡登记人）
    private Employee emp;         // 关联员工（连表带出姓名/工号/部门）

    // 查询条件临时字段：员工姓名模糊匹配，不落库
    private String empName;

    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    public Integer getEmpId() {return empId;}
    public void setEmpId(Integer empId) {this.empId = empId;}
    public String getAttendDate() {return attendDate;}
    public void setAttendDate(String attendDate) {this.attendDate = attendDate;}
    public String getCheckIn() {return checkIn;}
    public void setCheckIn(String checkIn) {this.checkIn = checkIn;}
    public String getCheckOut() {return checkOut;}
    public void setCheckOut(String checkOut) {this.checkOut = checkOut;}
    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}
    public String getRemark() {return remark;}
    public void setRemark(String remark) {this.remark = remark;}
    public String getApprover() {return approver;}
    public void setApprover(String approver) {this.approver = approver;}
    public Employee getEmp() {return emp;}
    public void setEmp(Employee emp) {this.emp = emp;}
    public String getEmpName() {return empName;}
    public void setEmpName(String empName) {this.empName = empName;}

    @Override
    public String toString() {
        return "Attendance{" +
                "id=" + id +
                ", empId=" + empId +
                ", attendDate='" + attendDate + '\'' +
                ", checkIn='" + checkIn + '\'' +
                ", checkOut='" + checkOut + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
