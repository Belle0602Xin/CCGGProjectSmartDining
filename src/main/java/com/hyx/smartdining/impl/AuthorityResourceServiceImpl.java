package com.hyx.smartdining.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hyx.smartdining.entity.AuthorityResource;
import com.hyx.smartdining.mapper.AuthorityResourceMapper;
import com.hyx.smartdining.service.AuthorityResourceService;
import org.springframework.stereotype.Service;

@Service
public class AuthorityResourceServiceImpl extends ServiceImpl<AuthorityResourceMapper, AuthorityResource> implements AuthorityResourceService {
}