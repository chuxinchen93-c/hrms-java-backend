package com.ccx58.hrsys_ssm.dao;

import com.ccx58.hrsys_ssm.entity.Performance;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PerformanceDao {
    List<Performance> search(Performance condition);
    Performance searchById(Integer id);
    int add(Performance performance);
    int update(Performance performance);
    int delete(Integer id);
}
