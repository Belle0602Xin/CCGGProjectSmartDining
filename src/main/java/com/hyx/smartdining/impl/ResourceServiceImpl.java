package com.hyx.smartdining.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hyx.smartdining.entity.Resource;
import com.hyx.smartdining.mapper.ResourceMapper;
import com.hyx.smartdining.service.ResourceService;
import org.springframework.stereotype.Service;

@Service
public class ResourceServiceImpl extends ServiceImpl<ResourceMapper, Resource> implements ResourceService {
}