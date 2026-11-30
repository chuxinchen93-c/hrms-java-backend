package com.ccx58.hrsys_ssm.controller;

import com.ccx58.hrsys_ssm.entity.Salary;
import com.ccx58.hrsys_ssm.service.SalaryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("sal")
@Tag(name = "Salary Controller", description = "薪酬工资接口")
public class SalaryController {

    @Autowired
    SalaryService salaryService;

    @Operation(summary = "search salary", description = "根据条件查询薪资记录")
    @GetMapping
    public List<Salary> search(Salary condition) {
        return salaryService.search(condition);
    }

    @Operation(summary = "search salary by id", description = "根据ID查询薪资记录")
    @GetMapping("{id}")
    public Salary search(@Parameter(description = "薪资id", name = "id", required = true) @PathVariable Integer id) {
        return salaryService.searchById(id);
    }

    @Operation(summary = "add salary", description = "新增薪资记录")
    @PostMapping
    public boolean add(@RequestBody Salary salary) {
        return salaryService.add(salary);
    }

    @Operation(summary = "update salary", description = "修改薪资记录")
    @PutMapping
    public boolean update(@RequestBody Salary salary) {
        return salaryService.update(salary);
    }

    @Operation(summary = "delete salary", description = "删除薪资记录")
    @DeleteMapping("{id}")
    public boolean delete(@Parameter(description = "薪资id", name = "id", required = true) @PathVariable Integer id) {
        return salaryService.delete(id);
    }
}
