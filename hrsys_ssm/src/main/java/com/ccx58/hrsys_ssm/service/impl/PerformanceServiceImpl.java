package com.ccx58.hrsys_ssm.service.impl;

import com.ccx58.hrsys_ssm.dao.PerformanceDao;
import com.ccx58.hrsys_ssm.entity.Performance;
import com.ccx58.hrsys_ssm.service.PerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PerformanceServiceImpl implements PerformanceService {

    @Autowired
    private PerformanceDao performanceDao;

    @Override
    public List<Performance> search(Performance condition) {
        return performanceDao.search(condition);
    }

    @Override
    public Performance searchById(Integer id) {
        return performanceDao.searchById(id);
    }

    @Override
    public boolean add(Performance performance) {
        return performanceDao.add(performance) > 0;
    }

    @Override
    public boolean update(Performance performance) {
        return performanceDao.update(performance) > 0;
    }

    @Override
    public boolean delete(Integer id) {
        return performanceDao.delete(id) > 0;
    }
}
