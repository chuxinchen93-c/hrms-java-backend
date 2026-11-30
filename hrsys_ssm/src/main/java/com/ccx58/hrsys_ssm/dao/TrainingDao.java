package com.ccx58.hrsys_ssm.dao;

import com.ccx58.hrsys_ssm.entity.Training;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface TrainingDao {
    List<Training> search(Training condition);
    Training searchById(Integer id);
    int add(Training training);
    int update(Training training);
    int delete(Integer id);
}
