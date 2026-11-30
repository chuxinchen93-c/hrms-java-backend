package com.ccx58.hrsys_ssm.service;

import com.ccx58.hrsys_ssm.entity.Performance;
import java.util.List;

public interface PerformanceService {
    List<Performance> search(Performance condition);
    Performance searchById(Integer id);
    boolean add(Performance performance);
    boolean update(Performance performance);
    boolean delete(Integer id);
}
