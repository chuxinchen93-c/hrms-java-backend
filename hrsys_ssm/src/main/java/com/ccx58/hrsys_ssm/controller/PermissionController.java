package com.ccx58.hrsys_ssm.controller;

import com.ccx58.hrsys_ssm.entity.Permission;
import com.ccx58.hrsys_ssm.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/perm")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    @GetMapping
    public List<Permission> search() {
        return permissionService.search();
    }

    @GetMapping("{id}")
    public Permission searchById(@PathVariable Integer id) {
        return permissionService.searchById(id);
    }

    @PostMapping
    public Integer add(@RequestBody Permission permission) {
        return permissionService.addReturnId(permission);
    }

    @PutMapping
    public boolean update(@RequestBody Permission permission) {
        return permissionService.update(permission);
    }

    @DeleteMapping("{id}")
    public boolean delete(@PathVariable Integer id) {
        return permissionService.delete(id);
    }
}
