package com.ccx58.hrsys_ssm.controller;

import com.ccx58.hrsys_ssm.entity.Department;
import com.ccx58.hrsys_ssm.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/dep")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // 查询全部部门 GET  http://localhost:8090/dep
    @GetMapping
    public List<Department> findAll(){
        return departmentService.search();
    }

    // 根据id查询单个部门 GET  http://localhost:8090/dep/1  （\\d+ 限定只匹配数字id）
    @GetMapping("/{id:\\d+}")
    public Department findById(@PathVariable Integer id){
        return departmentService.searchById(id);
    }

    // 新增部门 POST  http://localhost:8090/dep/add
    @PostMapping("/add")
    public String add(@RequestBody Department department){
        boolean result = departmentService.add(department);
        return result ? "添加成功" : "添加失败";
    }

    // 修改部门 PUT  http://localhost:8090/dep/update
    @PutMapping("/update")
    public String update(@RequestBody Department department){
        boolean result = departmentService.update(department);
        return result ? "修改成功" : "修改失败";
    }

    // 删除部门 DELETE  http://localhost:8090/dep/1  （\\d+ 限定只匹配数字id）
    @DeleteMapping("/{id:\\d+}")
    public String delete(@PathVariable Integer id){
        boolean result = departmentService.delete(id);
        return result ? "删除成功" : "删除失败";
    }
}
