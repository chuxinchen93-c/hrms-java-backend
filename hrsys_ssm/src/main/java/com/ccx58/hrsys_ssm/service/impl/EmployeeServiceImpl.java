package com.ccx58.hrsys_ssm.service.impl;

import com.ccx58.hrsys_ssm.dao.EmployeeDao;
import com.ccx58.hrsys_ssm.entity.Employee;
import com.ccx58.hrsys_ssm.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeDao employeeDao;

    @Override
    public List<Employee> search(Employee condition) {
        return employeeDao.search(condition);
    }

    @Override
    public Employee searchById(Integer id) {
        return employeeDao.searchById(id);
    }

    @Override
    public boolean add(Employee emp) {
        return employeeDao.add(emp) > 0;
    }

    @Override
    public boolean update(Employee emp) {
        return employeeDao.update(emp) > 0;
    }

    @Override
    public boolean delete(Integer id) {
        return employeeDao.delete(id) > 0;
    }
}
