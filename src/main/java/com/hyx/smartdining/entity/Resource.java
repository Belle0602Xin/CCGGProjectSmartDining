package com.hyx.smartdining.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_resource")
public class Resource {
    @TableId
    private Long id;
    private String resourceName;
    private String path;
}