package com.ccx58.hrsys_ssm.entity;

public class Employee {
    private Integer id;
    private String number;   //员工编号 e_number
    private String name;     //姓名 e_name
    private String gender;   //性别 e_gender
    private Integer age;     //年龄 e_age
    private Integer depId;
    private Department dep;
    private String phone;    //手机号
    private String email;    //邮箱
    private String status;    //状态
    private String entryDate; //入职日期 entry_date

    //getter & setter 全部要有
    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    public String getNumber() {return number;}
    public void setNumber(String number) {this.number = number;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public String getGender() {return gender;}
    public void setGender(String gender) {this.gender = gender;}
    public Integer getAge() {return age;}
    public void setAge(Integer age) {this.age = age;}
    public Integer getDepId() {return depId;}
    public void setDepId(Integer depId) {this.depId = depId;}
    public Department getDep() {return dep;}
    public void setDep(Department dep) {this.dep = dep;}
    public String getPhone() {return phone;}
    public void setPhone(String phone) {this.phone = phone;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}
    public String getEntryDate() {return entryDate;}
    public void setEntryDate(String entryDate) {this.entryDate = entryDate;}

    //toString，打印结果，一定要有！
    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", number='" + number + '\'' +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", age=" + age +
                ", depId=" + depId +
                '}';
    }
}
