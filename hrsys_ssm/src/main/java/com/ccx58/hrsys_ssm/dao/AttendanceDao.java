package com.ccx58.hrsys_ssm.dao;

import com.ccx58.hrsys_ssm.entity.Attendance;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface AttendanceDao {

    List<Attendance> search(Attendance condition);
    Attendance searchById(Integer id);
    int add(Attendance attendance);
    int update(Attendance attendance);
    int delete(Integer id);

}
