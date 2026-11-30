package com.ccx58.hrsys_ssm.dao;

import com.ccx58.hrsys_ssm.entity.Role;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface RoleDao {
    List<Role> search();

    Role searchById(Integer id);

    int add(Role role);

    int update(Role role);

    int delete(Integer id);

    int deleteRolePermissions(Integer rId);

    int insertRolePermission(@Param("rId") Integer rId, @Param("pId") Integer pId);
}
