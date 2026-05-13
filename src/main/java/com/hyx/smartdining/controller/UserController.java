package com.hyx.smartdining.controller;

import com.hyx.smartdining.entity.User;
import com.hyx.smartdining.entity.UserRole;
import com.hyx.smartdining.service.UserService;
import com.hyx.smartdining.mapper.UserRoleMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "用户模块")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Operation(summary = "创建用户")
    @PostMapping
    public String createUser(@RequestBody User user) {
        boolean saved = userService.save(user);
        return saved ? "Created" : "Failed";
    }

    @Operation(summary = "给用户分配角色")
    @PostMapping("/{userId}/roles")
    public String assignRoles(@PathVariable Long userId, @RequestBody UserRole userRole) {
        userRole.setUserId(userId);
        int result = userRoleMapper.insert(userRole);
        return result > 0 ? "Assigned" : "Failed";
    }
}