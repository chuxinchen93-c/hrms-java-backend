package com.ccx58.hrsys_ssm.service.impl;

import com.ccx58.hrsys_ssm.dao.DepartmentDao;
import com.ccx58.hrsys_ssm.entity.Department;
import com.ccx58.hrsys_ssm.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentDao departmentDao;

    @Override
    public List<Department> search() {
        return departmentDao.search();
    }

    @Override
    public Department searchById(Integer id) {
        return departmentDao.searchById(id);
    }

    @Override
    public boolean add(Department dep) {
        return departmentDao.add(dep) > 0;
    }

    @Override
    public boolean update(Department dep) {
        return departmentDao.update(dep) > 0;
    }

    @Override
    public boolean delete(Integer id) {
        return departmentDao.delete(id) > 0;
    }
}
