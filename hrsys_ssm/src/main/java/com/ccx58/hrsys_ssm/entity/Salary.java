package com.ccx58.hrsys_ssm.entity;

public class Salary {
    private Integer id;
    private Integer empId;
    private String salaryMonth;   // 薪资月份 salary_month
    private Double base;          // 基本工资
    private Double perfBonus;     // 绩效奖金 perf_bonus
    private Double allowance;     // 补贴
    private Double social;        // 社保公积金
    private Double tax;           // 个税
    private Double gross;         // 应发
    private Double net;           // 实发
    private Employee emp;         // 关联员工
    private String empName;       // 查询临时字段：姓名模糊匹配
    private Integer depId;        // 查询临时字段：部门筛选

    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    public Integer getEmpId() {return empId;}
    public void setEmpId(Integer empId) {this.empId = empId;}
    public String getSalaryMonth() {return salaryMonth;}
    public void setSalaryMonth(String salaryMonth) {this.salaryMonth = salaryMonth;}
    public Double getBase() {return base;}
    public void setBase(Double base) {this.base = base;}
    public Double getPerfBonus() {return perfBonus;}
    public void setPerfBonus(Double perfBonus) {this.perfBonus = perfBonus;}
    public Double getAllowance() {return allowance;}
    public void setAllowance(Double allowance) {this.allowance = allowance;}
    public Double getSocial() {return social;}
    public void setSocial(Double social) {this.social = social;}
    public Double getTax() {return tax;}
    public void setTax(Double tax) {this.tax = tax;}
    public Double getGross() {return gross;}
    public void setGross(Double gross) {this.gross = gross;}
    public Double getNet() {return net;}
    public void setNet(Double net) {this.net = net;}
    public Employee getEmp() {return emp;}
    public void setEmp(Employee emp) {this.emp = emp;}
    public String getEmpName() {return empName;}
    public void setEmpName(String empName) {this.empName = empName;}
    public Integer getDepId() {return depId;}
    public void setDepId(Integer depId) {this.depId = depId;}
}
