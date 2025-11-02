package com.project.pet.auth.controller;

import com.project.pet.auth.domain.LoginDto;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.service.MailCaptchaServiceImpl;
import com.project.pet.service.UserService;
import com.project.pet.auth.wx.WxLoginService;
import com.project.pet.auth.wx.domain.TokenRefreshRequest;
import com.project.pet.auth.wx.domain.TokenRefreshResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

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
    @Autowired
    private MailCaptchaServiceImpl mailCaptchaService;

    @Autowired
    private WxLoginService wxLoginService;

    /**
     * 登录
     *
     * @param loginDto
     * @return
     */
    @PostMapping("login")
    public Response<String> login(@RequestBody LoginDto loginDto) {
        return userService.login(loginDto);
    }

    @PostMapping("register")
    public Response<String> register(@RequestBody LoginDto loginDto) {
        return userService.register(loginDto);
    }

    @PostMapping("changePassword")
    public Response<String> changePassword(@RequestBody LoginDto loginDto) {
        return userService.changePassword(loginDto);
    }

    @PostMapping("sendCaptcha")
    public Response<String> sendCaptcha(@RequestBody LoginDto loginDto) {
        return mailCaptchaService.sendCaptcha(loginDto.getEmail());
    }

    /**
     * 刷新token
     */
    @PostMapping("/refreshToken")
    public Response<TokenRefreshResult> refreshToken(
            @Valid @RequestBody TokenRefreshRequest request) {
        TokenRefreshResult tokenRefreshResult = wxLoginService.refreshToken(request.getToken());
        return ResponseFactory.success(tokenRefreshResult);
    }
}
