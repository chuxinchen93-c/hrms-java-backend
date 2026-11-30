package com.ccx58.hrsys_ssm.entity;

public class Department {
    private Integer id;
    private String name;
    private Integer number;
    private String leader;
    private String phone;
    private String deptPhone;
    private String email;
    private String establishDate;

    public Department(){}
    public Department(Integer id, String name, Integer number) {
        this.id = id;
        this.name = name;
        this.number = number;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getNumber() {
        return number;
    }
    public void setNumber(Integer number) {
        this.number = number;
    }
    public String getLeader() {
        return leader;
    }
    public void setLeader(String leader) {
        this.leader = leader;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getDeptPhone() {
        return deptPhone;
    }
    public void setDeptPhone(String deptPhone) {
        this.deptPhone = deptPhone;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getEstablishDate() {
        return establishDate;
    }
    public void setEstablishDate(String establishDate) {
        this.establishDate = establishDate;
    }

    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", number=" + number +
                ", leader='" + leader + '\'' +
                ", phone='" + phone + '\'' +
                ", deptPhone='" + deptPhone + '\'' +
                ", email='" + email + '\'' +
                ", establishDate='" + establishDate + '\'' +
                '}';
    }
}
