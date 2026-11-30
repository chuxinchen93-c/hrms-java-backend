package com.ccx58.hrsys_ssm.entity;

public class Permission {
    private Integer id;
    private String code;
    private String name;
    private String groupCode;
    private String groupName;
    private String description;
    private String status;
    private Integer roleCount;

    public Permission() {}

    public Permission(Integer id, String code, String name) {
        this.id = id;
        this.code = code;
        this.name = name;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGroupCode() { return groupCode; }
    public void setGroupCode(String groupCode) { this.groupCode = groupCode; }
    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getRoleCount() { return roleCount; }
    public void setRoleCount(Integer roleCount) { this.roleCount = roleCount; }

    @Override
    public String toString() {
        return "Permission{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", groupCode='" + groupCode + '\'' +
                ", groupName='" + groupName + '\'' +
                ", description='" + description + '\'' +
                ", status='" + status + '\'' +
                ", roleCount=" + roleCount +
                '}';
    }
}
