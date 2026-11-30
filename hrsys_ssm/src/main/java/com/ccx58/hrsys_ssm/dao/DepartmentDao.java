package com.ccx58.hrsys_ssm.dao;

import com.ccx58.hrsys_ssm.entity.Department;
import java.util.List;

public interface DepartmentDao {
    public List<Department> search();
    public Department searchById(Integer id);
    public int add(Department dep);
    public int update(Department dep);
    public int delete(int id);
}
