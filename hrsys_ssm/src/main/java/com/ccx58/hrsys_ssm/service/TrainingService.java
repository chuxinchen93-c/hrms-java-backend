package com.ccx58.hrsys_ssm.service;

import com.ccx58.hrsys_ssm.entity.Training;
import java.util.List;

public interface TrainingService {
    List<Training> search(Training condition);
    Training searchById(Integer id);
    boolean add(Training training);
    boolean update(Training training);
    boolean delete(Integer id);
}
