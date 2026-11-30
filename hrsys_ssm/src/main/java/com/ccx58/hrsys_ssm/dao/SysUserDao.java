package com.ccx58.hrsys_ssm.dao;

import com.ccx58.hrsys_ssm.entity.SysUser;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface SysUserDao {
    List<SysUser> search();

    SysUser searchById(Integer id);

    SysUser searchByUsername(@Param("username") String username);

    int add(SysUser user);

    int update(SysUser user);

    int delete(Integer id);

    int deleteUserRoles(Integer uId);

    int insertUserRole(@Param("uId") Integer uId, @Param("rId") Integer rId);
}
