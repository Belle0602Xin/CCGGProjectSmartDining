package com.hyx.smartdining.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.hyx.smartdining.entity.User;

import java.util.List;

public interface UserService extends IService<User> {
    void assignRoles(Long userId, List<Long> roleIds);
}


