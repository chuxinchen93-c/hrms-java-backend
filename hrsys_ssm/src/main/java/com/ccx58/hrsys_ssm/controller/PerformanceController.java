package com.ccx58.hrsys_ssm.controller;

import com.ccx58.hrsys_ssm.entity.Performance;
import com.ccx58.hrsys_ssm.service.PerformanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("perf")
@Tag(name = "Performance Controller", description = "绩效考核接口")
public class PerformanceController {

    @Autowired
    PerformanceService performanceService;

    @Operation(summary = "search performance", description = "根据条件查询绩效记录")
    @GetMapping
    public List<Performance> search(Performance condition) {
        return performanceService.search(condition);
    }

    @Operation(summary = "search performance by id", description = "根据ID查询绩效记录")
    @GetMapping("{id}")
    public Performance search(@Parameter(description = "绩效id", name = "id", required = true) @PathVariable Integer id) {
        return performanceService.searchById(id);
    }

    @Operation(summary = "add performance", description = "新增绩效记录")
    @PostMapping
    public boolean add(@RequestBody Performance performance) {
        return performanceService.add(performance);
    }

    @Operation(summary = "update performance", description = "修改绩效记录")
    @PutMapping
    public boolean update(@RequestBody Performance performance) {
        return performanceService.update(performance);
    }

    @Operation(summary = "delete performance", description = "删除绩效记录")
    @DeleteMapping("{id}")
    public boolean delete(@Parameter(description = "绩效id", name = "id", required = true) @PathVariable Integer id) {
        return performanceService.delete(id);
    }
}
