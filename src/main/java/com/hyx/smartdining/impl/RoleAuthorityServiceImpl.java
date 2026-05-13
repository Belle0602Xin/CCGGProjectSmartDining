package com.hyx.smartdining.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hyx.smartdining.entity.RoleAuthority;
import com.hyx.smartdining.mapper.RoleAuthorityMapper;
import com.hyx.smartdining.service.RoleAuthorityService;
import org.springframework.stereotype.Service;

@Service
public class RoleAuthorityServiceImpl extends ServiceImpl<RoleAuthorityMapper, RoleAuthority> implements RoleAuthorityService {
}