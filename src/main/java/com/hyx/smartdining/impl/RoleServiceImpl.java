package com.hyx.smartdining.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hyx.smartdining.entity.Role;
import com.hyx.smartdining.mapper.RoleMapper;
import com.hyx.smartdining.service.RoleService;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {
}