package com.ccx58.hrsys_ssm.service.impl;

import com.ccx58.hrsys_ssm.dao.SysUserDao;
import com.ccx58.hrsys_ssm.entity.SysUser;
import com.ccx58.hrsys_ssm.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SysUserServiceImpl implements SysUserService {

    @Autowired
    private SysUserDao sysUserDao;

    @Override
    public List<SysUser> search() {
        return sysUserDao.search();
    }

    @Override
    public SysUser searchById(Integer id) {
        return sysUserDao.searchById(id);
    }

    @Override
    public SysUser login(String username, String password) {
        SysUser u = sysUserDao.searchByUsername(username);
        if (u == null) return null;
        if (u.getPassword() != null && u.getPassword().equals(password)) return u;
        return null;
    }

    @Override
    public boolean register(SysUser user) {
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) return false;
        String name = user.getUsername().trim();
        if (sysUserDao.searchByUsername(name) != null) return false;
        user.setUsername(name);
        if (user.getRealName() == null || user.getRealName().trim().isEmpty()) {
            user.setRealName(name);
        }
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            user.setPassword("123456");
        }
        user.setStatus("enabled");
        return sysUserDao.add(user) > 0;
    }

    @Override
    public boolean add(SysUser user) {
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            user.setPassword("123456");
        }
        if (user.getStatus() == null || user.getStatus().isEmpty()) {
            user.setStatus("pending");
        }
        int rows = sysUserDao.add(user);
        if (rows > 0 && user.getRoleId() != null) {
            sysUserDao.deleteUserRoles(user.getId());
            sysUserDao.insertUserRole(user.getId(), user.getRoleId());
        }
        return rows > 0;
    }

    @Override
    public boolean update(SysUser user) {
        return sysUserDao.update(user) > 0;
    }

    @Override
    public boolean delete(Integer id) {
        sysUserDao.deleteUserRoles(id);
        return sysUserDao.delete(id) > 0;
    }

    @Override
    public boolean assignRoles(Integer uId, List<Integer> roleIds) {
        sysUserDao.deleteUserRoles(uId);
        if (roleIds != null) {
            for (Integer rId : roleIds) {
                sysUserDao.insertUserRole(uId, rId);
            }
        }
        return true;
    }
}
