package com.project.pet.auth.controller;

import com.project.pet.auth.domain.LoginDto;
import com.project.pet.domain.Response;
import com.project.pet.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 登录控制器
 *
 * @Author 邹强 *
 * @Date 2024/7/8 *
 * @Version 1.0.0 *
 */
@RestController
@RequestMapping("/")
public class LoginController {

    @Autowired
    private UserService userService;

    /**
     * 登录
     *
     * @param loginDto
     * @return
     */
    @PostMapping("login")
    public Response<String> login(@RequestBody LoginDto loginDto) {
        return userService.login(loginDto.getUsername(), loginDto.getPassword());
    }

    @PostMapping("register")
    public Response<String> register(@RequestBody LoginDto loginDto) {
        return userService.register(loginDto);
    }
}
