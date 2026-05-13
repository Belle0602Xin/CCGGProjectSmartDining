package com.hyx.smartdining.controller;

import com.hyx.smartdining.entity.Authority;
import com.hyx.smartdining.entity.AuthorityResource;
import com.hyx.smartdining.service.AuthorityResourceService;
import com.hyx.smartdining.service.AuthorityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/authorities")
@Tag(name = "权限模块")
public class AuthorityController {

    @Autowired
    private AuthorityService authorityService;

    @Autowired
    private AuthorityResourceService authorityResourceService;

    @GetMapping
    @Operation(summary = "查询所有权限")
    public List<Authority> getAllAuthorities() {
        return authorityService.list();
    }

    @PostMapping
    @Operation(summary = "新增权限")
    public String createAuthority(@RequestBody Authority authority) {
        authorityService.save(authority);
        return "Created";
    }

    @PostMapping("/{authorityId}/resources")
    @Operation(summary = "给权限分配资源")
    public String assignResources(@PathVariable Long authorityId, @RequestBody AuthorityResource authorityResource) {
        authorityResource.setAuthorityId(authorityId);
        authorityResourceService.save(authorityResource);
        return "Assigned";
    }
}