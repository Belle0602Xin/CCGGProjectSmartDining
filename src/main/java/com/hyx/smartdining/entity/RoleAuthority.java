package com.hyx.smartdining.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_role_authority")
public class RoleAuthority {
    @TableId
    private Long roleId;
    private Long authorityId;
}