package com.ccx58.hrsys_ssm.service.impl;

import com.ccx58.hrsys_ssm.dao.AttendanceDao;
import com.ccx58.hrsys_ssm.entity.Attendance;
import com.ccx58.hrsys_ssm.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceDao attendanceDao;

    @Override
    public List<Attendance> search(Attendance condition) {
        return attendanceDao.search(condition);
    }

    @Override
    public Attendance searchById(Integer id) {
        return attendanceDao.searchById(id);
    }

    @Override
    public boolean add(Attendance attendance) {
        return attendanceDao.add(attendance) > 0;
    }

    @Override
    public boolean update(Attendance attendance) {
        return attendanceDao.update(attendance) > 0;
    }

    @Override
    public boolean delete(Integer id) {
        return attendanceDao.delete(id) > 0;
    }
}
