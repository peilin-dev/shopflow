package com.shopflow.module.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shopflow.module.user.entity.User;
import com.shopflow.module.user.vo.UserVO;

public interface UserService extends IService<User> {

    // Register
    void register(String username, String password);

    // Login, returns token
    String login(String username, String password);

    // Get user info
    UserVO getUserInfo(Long userId);
}