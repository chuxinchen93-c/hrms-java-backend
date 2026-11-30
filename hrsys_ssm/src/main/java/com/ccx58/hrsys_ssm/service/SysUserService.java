package com.ccx58.hrsys_ssm.service;

import com.ccx58.hrsys_ssm.entity.SysUser;
import java.util.List;

public interface SysUserService {
    List<SysUser> search();

    SysUser searchById(Integer id);

    SysUser login(String username, String password);

    boolean register(SysUser user);

    boolean add(SysUser user);

    boolean update(SysUser user);

    boolean delete(Integer id);

    boolean assignRoles(Integer uId, List<Integer> roleIds);
}
