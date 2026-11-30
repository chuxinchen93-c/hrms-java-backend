package com.ccx58.hrsys_ssm.dao;

import com.ccx58.hrsys_ssm.entity.Employee;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface EmployeeDao {

    // EmployeeDao 里面
    List<Employee> search(Employee condition);
    Employee searchById(Integer id);
    int add(Employee emp);
    int update(Employee emp);
    int delete(Integer id);

}
