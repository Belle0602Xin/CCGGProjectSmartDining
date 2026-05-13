package com.hyx.smartdining.controller;

import com.hyx.smartdining.entity.Resource;
import com.hyx.smartdining.service.ResourceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/resources")
@Tag(name = "资源模块")
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    @GetMapping
    @Operation(summary = "查询所有资源")
    public List<Resource> getAllResources() {
        return resourceService.list();
    }

    @PostMapping
    @Operation(summary = "新增资源")
    public String createResource(@RequestBody Resource resource) {
        resourceService.save(resource);
        return "Created";
    }
}