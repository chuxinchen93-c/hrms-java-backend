package com.ccx58.hrsys_ssm.service;

import com.ccx58.hrsys_ssm.entity.Role;
import java.util.List;

public interface RoleService {
    List<Role> search();

    Role searchById(Integer id);

    boolean add(Role role);

    boolean update(Role role);

    boolean delete(Integer id);

    boolean assignPermissions(Integer rId, List<Integer> permissionIds);
}
