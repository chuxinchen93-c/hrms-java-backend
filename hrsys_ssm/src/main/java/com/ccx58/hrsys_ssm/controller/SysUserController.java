package com.ccx58.hrsys_ssm.controller;

import com.ccx58.hrsys_ssm.entity.SysUser;
import com.ccx58.hrsys_ssm.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("/user")
public class SysUserController {

    @Autowired
    private SysUserService sysUserService;

    @GetMapping
    public List<SysUser> search() {
        return sysUserService.search();
    }

    @GetMapping("{id}")
    public SysUser searchById(@PathVariable Integer id) {
        return sysUserService.searchById(id);
    }

    @PostMapping
    public boolean add(@RequestBody SysUser user) {
        return sysUserService.add(user);
    }

    @PutMapping
    public boolean update(@RequestBody SysUser user) {
        return sysUserService.update(user);
    }

    @DeleteMapping("{id}")
    public boolean delete(@PathVariable Integer id) {
        return sysUserService.delete(id);
    }

    // 登录：POST /auth/login  body: {username, password}  返回用户（含角色），失败返回 null
    @PostMapping("/auth/login")
    public SysUser login(@RequestBody Map<String, String> body) {
        return sysUserService.login(body.get("username"), body.get("password"));
    }

    // 注册：POST /auth/register  body: {username, realName, password}  默认启用、不绑定角色
    @PostMapping("/auth/register")
    public boolean register(@RequestBody SysUser user) {
        return sysUserService.register(user);
    }

    // 用户分配角色：POST /user/{id}/roles  body: 角色id列表
    @PostMapping("{id}/roles")
    public boolean assignRoles(@PathVariable Integer id, @RequestBody List<Integer> roleIds) {
        return sysUserService.assignRoles(id, roleIds);
    }
}
