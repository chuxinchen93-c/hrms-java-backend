package com.ccx58.hrsys_ssm.service;

import com.ccx58.hrsys_ssm.entity.Salary;
import java.util.List;

public interface SalaryService {
    List<Salary> search(Salary condition);
    Salary searchById(Integer id);
    boolean add(Salary salary);
    boolean update(Salary salary);
    boolean delete(Integer id);
}
