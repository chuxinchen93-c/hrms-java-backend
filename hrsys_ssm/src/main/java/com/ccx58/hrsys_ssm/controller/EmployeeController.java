package com.ccx58.hrsys_ssm.controller;

import com.ccx58.hrsys_ssm.entity.Employee;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ccx58.hrsys_ssm.service.EmployeeService;
import com.ccx58.hrsys_ssm.service.DepartmentService;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("emp")
@Tag(name="Employee Controller",description = "员工接口")
public class EmployeeController {
    @Autowired
    EmployeeService empService;
    @Autowired
    DepartmentService departmentService;
    Logger logger= LoggerFactory.getLogger(EmployeeController.class);

    @Operation(summary = "search employee",description = "根据条件查询所有员工")
    @GetMapping
    public List<Employee> search( Employee condition){
        List<Employee> list = empService.search(condition);
        return list;
    }

    // 根据ID查询员工
    @Operation(summary = "search employee by id",description = "根据ID查询员工")
    @GetMapping("{id}")
    public Employee search(
            @Parameter(description = "员工id", name = "id", required = true)
            @PathVariable Integer id){
        Employee emp = empService.searchById(id);
        return emp;
    }

    // 新增用户
    @Operation(summary = "add employee",description = "新增员工")
    @PostMapping
    public boolean add(@RequestBody Employee emp){
        boolean flag = empService.add(emp);
        return flag;
    }

    // 修改用户
    @Operation(summary = "update employee",description = "修改员工")
    @PutMapping
    public boolean update(@RequestBody Employee emp){
        boolean flag = empService.update(emp);
        return flag;
    }

    // 删除用户
    @Operation(summary = "delete employee",description = "删除员工")
    @DeleteMapping("{id}")
    public boolean delete(
            @Parameter(description = "员工id", name = "id", required = true)
            @PathVariable Integer id){
        boolean flag = empService.delete(id);
        return flag;
    }
}
