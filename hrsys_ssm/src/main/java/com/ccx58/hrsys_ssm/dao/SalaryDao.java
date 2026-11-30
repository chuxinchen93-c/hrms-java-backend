package com.ccx58.hrsys_ssm.dao;

import com.ccx58.hrsys_ssm.entity.Salary;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface SalaryDao {
    List<Salary> search(Salary condition);
    Salary searchById(Integer id);
    int add(Salary salary);
    int update(Salary salary);
    int delete(Integer id);
}
