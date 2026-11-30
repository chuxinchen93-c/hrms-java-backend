package com.ccx58.hrsys_ssm.service.impl;

import com.ccx58.hrsys_ssm.dao.RoleDao;
import com.ccx58.hrsys_ssm.entity.Role;
import com.ccx58.hrsys_ssm.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleDao roleDao;

    @Override
    public List<Role> search() {
        return roleDao.search();
    }

    @Override
    public Role searchById(Integer id) {
        return roleDao.searchById(id);
    }

    @Override
    public boolean add(Role role) {
        return roleDao.add(role) > 0;
    }

    @Override
    public boolean update(Role role) {
        return roleDao.update(role) > 0;
    }

    @Override
    public boolean delete(Integer id) {
        roleDao.deleteRolePermissions(id);
        return roleDao.delete(id) > 0;
    }

    @Override
    public boolean assignPermissions(Integer rId, List<Integer> permissionIds) {
        roleDao.deleteRolePermissions(rId);
        if (permissionIds != null) {
            for (Integer pId : permissionIds) {
                roleDao.insertRolePermission(rId, pId);
            }
        }
        return true;
    }
}
