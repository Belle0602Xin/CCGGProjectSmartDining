package com.hyx.smartdining.controller;

import com.hyx.smartdining.entity.User;
import com.hyx.smartdining.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@Tag(name = "用户模块")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/add")
    @Operation(summary = "创建用户")
    public String addUser(@RequestBody User user) {
        userService.save(user);
        return "OK";
    }

    @PostMapping("/grant")
    @Operation(summary = "给用户分配角色")
    public String grant(@RequestParam Long userId, @RequestBody List<Long> roleIds) {
        userService.assignRoles(userId, roleIds);
        return "授权成功";
    }
}