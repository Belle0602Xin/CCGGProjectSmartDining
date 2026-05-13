package com.hyx.smartdining.controller;

import com.hyx.smartdining.entity.RoleAuthority;
import com.hyx.smartdining.service.RoleAuthorityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.hyx.smartdining.entity.Role;
import com.hyx.smartdining.service.RoleService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
@Tag(name = "角色模块")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private RoleAuthorityService roleAuthorityService;

    @GetMapping
    @Operation(summary = "获取角色列表")
    public List<Role> getAllRoles() {
        return roleService.list();
    }

    @PostMapping
    @Operation(summary = "新增角色")
    public String createRole(@RequestBody Role role) {
        roleService.save(role);
        return "Created";
    }

    @PostMapping("/{roleId}/authorities")
    @Operation(summary = "给角色分配权限")
    public String assignAuthorities(@PathVariable Long roleId, @RequestBody RoleAuthority roleAuthority) {
        roleAuthority.setRoleId(roleId);
        roleAuthorityService.save(roleAuthority);
        return "Assigned";
    }
}