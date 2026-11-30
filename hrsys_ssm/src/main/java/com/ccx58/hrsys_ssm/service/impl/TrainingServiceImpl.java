package com.ccx58.hrsys_ssm.service.impl;

import com.ccx58.hrsys_ssm.dao.TrainingDao;
import com.ccx58.hrsys_ssm.entity.Training;
import com.ccx58.hrsys_ssm.service.TrainingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TrainingServiceImpl implements TrainingService {

    @Autowired
    private TrainingDao trainingDao;

    @Override
    public List<Training> search(Training condition) {
        return trainingDao.search(condition);
    }

    @Override
    public Training searchById(Integer id) {
        return trainingDao.searchById(id);
    }

    @Override
    public boolean add(Training training) {
        return trainingDao.add(training) > 0;
    }

    @Override
    public boolean update(Training training) {
        return trainingDao.update(training) > 0;
    }

    @Override
    public boolean delete(Integer id) {
        return trainingDao.delete(id) > 0;
    }
}
