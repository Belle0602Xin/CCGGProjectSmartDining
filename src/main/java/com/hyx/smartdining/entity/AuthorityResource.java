package com.hyx.smartdining.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_authority_resource")
public class AuthorityResource {
    @TableId
    private Long authorityId;
    private Long resourceId;
}