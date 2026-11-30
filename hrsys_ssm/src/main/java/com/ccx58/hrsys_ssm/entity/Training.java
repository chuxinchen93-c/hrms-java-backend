package com.ccx58.hrsys_ssm.entity;

public class Training {
    private Integer id;
    private String course;       // 课程名
    private String trainer;      // 讲师
    private String category;     // 类型：技能/管理/合规
    private Integer empId;
    private String status;       // 已完成/进行中/未开始
    private String startDate;    // 开始日期
    private String finishDate;   // 完成日期
    private Integer score;       // 完成评分
    private String certificate;  // 证书
    private String remark;
    private Employee emp;
    private String empName;

    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    public String getCourse() {return course;}
    public void setCourse(String course) {this.course = course;}
    public String getTrainer() {return trainer;}
    public void setTrainer(String trainer) {this.trainer = trainer;}
    public String getCategory() {return category;}
    public void setCategory(String category) {this.category = category;}
    public Integer getEmpId() {return empId;}
    public void setEmpId(Integer empId) {this.empId = empId;}
    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}
    public String getStartDate() {return startDate;}
    public void setStartDate(String startDate) {this.startDate = startDate;}
    public String getFinishDate() {return finishDate;}
    public void setFinishDate(String finishDate) {this.finishDate = finishDate;}
    public Integer getScore() {return score;}
    public void setScore(Integer score) {this.score = score;}
    public String getCertificate() {return certificate;}
    public void setCertificate(String certificate) {this.certificate = certificate;}
    public String getRemark() {return remark;}
    public void setRemark(String remark) {this.remark = remark;}
    public Employee getEmp() {return emp;}
    public void setEmp(Employee emp) {this.emp = emp;}
    public String getEmpName() {return empName;}
    public void setEmpName(String empName) {this.empName = empName;}
}
