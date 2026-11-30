package com.ccx58.hrsys_ssm.controller;

import com.ccx58.hrsys_ssm.entity.Attendance;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ccx58.hrsys_ssm.service.AttendanceService;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("att")
@Tag(name="Attendance Controller",description = "考勤接口")
public class AttendanceController {
    @Autowired
    AttendanceService attService;
    Logger logger = LoggerFactory.getLogger(AttendanceController.class);

    @Operation(summary = "search attendance", description = "根据条件查询考勤记录")
    @GetMapping
    public List<Attendance> search(Attendance condition) {
        return attService.search(condition);
    }

    @Operation(summary = "search attendance by id", description = "根据ID查询考勤记录")
    @GetMapping("{id}")
    public Attendance search(
            @Parameter(description = "考勤id", name = "id", required = true)
            @PathVariable Integer id) {
        return attService.searchById(id);
    }

    @Operation(summary = "add attendance", description = "新增考勤记录")
    @PostMapping
    public boolean add(@RequestBody Attendance attendance) {
        return attService.add(attendance);
    }

    @Operation(summary = "update attendance", description = "修改考勤记录")
    @PutMapping
    public boolean update(@RequestBody Attendance attendance) {
        return attService.update(attendance);
    }

    @Operation(summary = "delete attendance", description = "删除考勤记录")
    @DeleteMapping("{id}")
    public boolean delete(
            @Parameter(description = "考勤id", name = "id", required = true)
            @PathVariable Integer id) {
        return attService.delete(id);
    }
}
