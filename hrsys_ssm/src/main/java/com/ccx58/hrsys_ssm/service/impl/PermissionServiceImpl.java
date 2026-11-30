package com.ccx58.hrsys_ssm.service.impl;

import com.ccx58.hrsys_ssm.dao.PermissionDao;
import com.ccx58.hrsys_ssm.entity.Permission;
import com.ccx58.hrsys_ssm.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionService {

    @Autowired
    private PermissionDao permissionDao;

    @Override
    public List<Permission> search() {
        return permissionDao.search();
    }

    @Override
    public Permission searchById(Integer id) {
        return permissionDao.searchById(id);
    }

    @Override
    public boolean add(Permission permission) {
        return permissionDao.add(permission) > 0;
    }

    @Override
    public Integer addReturnId(Permission permission) {
        permissionDao.add(permission);
        return permission.getId();
    }

    @Override
    public boolean update(Permission permission) {
        return permissionDao.update(permission) > 0;
    }

    @Override
    public boolean delete(Integer id) {
        return permissionDao.delete(id) > 0;
    }
}
