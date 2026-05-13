package com.hyx.smartdining.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_authority")
public class Authority {
    @TableId
    private Long id;
    private String authorityName;
    private String remark;
}