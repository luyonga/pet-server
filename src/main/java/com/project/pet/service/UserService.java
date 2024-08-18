package com.project.pet.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.project.pet.auth.domain.LoginDto;
import com.project.pet.domain.User;

/**
 * 用户服务
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
public interface UserService extends IService<User> {

    User getUserByUsername(String username);

    String login(String username, String password);

    String register(LoginDto loginDto);
}
