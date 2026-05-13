package com.hyx.smartdining.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hyx.smartdining.entity.Authority;
import com.hyx.smartdining.mapper.AuthorityMapper;
import com.hyx.smartdining.service.AuthorityService;
import org.springframework.stereotype.Service;

@Service
public class AuthorityServiceImpl extends ServiceImpl<AuthorityMapper, Authority> implements AuthorityService {
}