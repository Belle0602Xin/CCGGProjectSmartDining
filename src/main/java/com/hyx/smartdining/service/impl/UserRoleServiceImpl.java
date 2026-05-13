package com.hyx.smartdining.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hyx.smartdining.mapper.UserRoleMapper;
import com.hyx.smartdining.entity.UserRole;
import com.hyx.smartdining.service.UserRoleService;
import org.springframework.stereotype.Service;

@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRole> implements UserRoleService {
}