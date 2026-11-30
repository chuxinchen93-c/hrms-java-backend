package com.ccx58.hrsys_ssm.service.impl;

import com.ccx58.hrsys_ssm.dao.SalaryDao;
import com.ccx58.hrsys_ssm.entity.Salary;
import com.ccx58.hrsys_ssm.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SalaryServiceImpl implements SalaryService {

    @Autowired
    private SalaryDao salaryDao;

    private void calc(Salary s) {
        double base = nz(s.getBase()), perf = nz(s.getPerfBonus()), allow = nz(s.getAllowance());
        double social = nz(s.getSocial()), tax = nz(s.getTax());
        double gross = base + perf + allow;
        s.setGross(round2(gross));
        s.setNet(round2(gross - social - tax));
    }

    private double nz(Double v) { return v == null ? 0 : v; }
    private double round2(double v) { return Math.round(v * 100.0) / 100.0; }

    @Override
    public List<Salary> search(Salary condition) {
        return salaryDao.search(condition);
    }

    @Override
    public Salary searchById(Integer id) {
        return salaryDao.searchById(id);
    }

    @Override
    public boolean add(Salary salary) {
        calc(salary);
        return salaryDao.add(salary) > 0;
    }

    @Override
    public boolean update(Salary salary) {
        calc(salary);
        return salaryDao.update(salary) > 0;
    }

    @Override
    public boolean delete(Integer id) {
        return salaryDao.delete(id) > 0;
    }
}
