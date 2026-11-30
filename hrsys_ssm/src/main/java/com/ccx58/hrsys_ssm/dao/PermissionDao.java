package com.ccx58.hrsys_ssm.dao;

import com.ccx58.hrsys_ssm.entity.Permission;
import java.util.List;

public interface PermissionDao {
    List<Permission> search();

    Permission searchById(Integer id);

    int add(Permission permission);

    int update(Permission permission);

    int delete(Integer id);
}
