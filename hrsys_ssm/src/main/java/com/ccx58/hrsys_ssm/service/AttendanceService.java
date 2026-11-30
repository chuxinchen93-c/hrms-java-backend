package com.ccx58.hrsys_ssm.service;

import com.ccx58.hrsys_ssm.entity.Attendance;
import java.util.List;

public interface AttendanceService {
    List<Attendance> search(Attendance condition);
    Attendance searchById(Integer id);
    boolean add(Attendance attendance);
    boolean update(Attendance attendance);
    boolean delete(Integer id);
}
