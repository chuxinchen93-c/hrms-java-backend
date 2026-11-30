package com.ccx58.hrsys_ssm.controller;

import com.ccx58.hrsys_ssm.entity.Role;
import com.ccx58.hrsys_ssm.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    public List<Role> search() {
        return roleService.search();
    }

    @GetMapping("{id}")
    public Role searchById(@PathVariable Integer id) {
        return roleService.searchById(id);
    }

    @PostMapping
    public boolean add(@RequestBody Role role) {
        return roleService.add(role);
    }

    @PutMapping
    public boolean update(@RequestBody Role role) {
        return roleService.update(role);
    }

    @DeleteMapping("{id}")
    public boolean delete(@PathVariable Integer id) {
        return roleService.delete(id);
    }

    // 角色分配权限：POST /role/{id}/permissions  body: 权限id列表
    @PostMapping("{id}/permissions")
    public boolean assignPermissions(@PathVariable Integer id, @RequestBody List<Integer> permissionIds) {
        return roleService.assignPermissions(id, permissionIds);
    }
}
