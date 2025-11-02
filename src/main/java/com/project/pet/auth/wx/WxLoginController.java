package com.project.pet.auth.wx;

import cn.binarywang.wx.miniapp.bean.WxMaUserInfo;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.auth.wx.domain.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 微信小程序
 */
@RestController
@RequestMapping("/wx")
@Slf4j
@Validated
public class WxLoginController {

    @Autowired
    private WxLoginService wxLoginService;

    /**
     * 小程序登录接口
     */
    @PostMapping("/login")
    public Response<LoginResult> login(@Valid @RequestBody LoginRequest request) {
        LoginResult login = wxLoginService.login(request.getCode());
        return ResponseFactory.success(login);
    }

    /**
     * 解密用户信息
     */
    @PostMapping("/userInfo")
    public Response<WxMaUserInfo> getUserInfo(
            @Valid @RequestBody UserInfoRequest request) {
        WxMaUserInfo userInfo = wxLoginService.decryptUserInfo(request.getEncryptedData(), request.getIv());
        return ResponseFactory.success(userInfo);

    }

}