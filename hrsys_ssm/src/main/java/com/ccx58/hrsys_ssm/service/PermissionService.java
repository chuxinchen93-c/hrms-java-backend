package com.ccx58.hrsys_ssm.service;

import com.ccx58.hrsys_ssm.entity.Permission;
import java.util.List;

public interface PermissionService {
    List<Permission> search();

    Permission searchById(Integer id);

    boolean add(Permission permission);

    Integer addReturnId(Permission permission);

    boolean update(Permission permission);

    boolean delete(Integer id);
}
