package com.hyx.smartdining.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hyx.smartdining.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
