package com.project.pet.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * 登录控制器
 *
 * @Author 邹强 *
 * @Date 2024/7/8 *
 * @Version 1.0.0 *
 */
@RestController
@RequestMapping("/pet")
public class LoginController {


    @Autowired
    private AuthenticationManager authenticationManager;

    /**
     * 登录
     *
     * @param loginDto
     * @return
     */
    @PostMapping("login")
    public String login(@RequestBody LoginDto loginDto) {
        // 用户名和密码
        UsernamePasswordAuthenticationToken usernamePassword = new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword());
        // 登录逻辑
        Authentication authentication = authenticationManager.authenticate(usernamePassword);
        PetUserDetailService userDetailService = (PetUserDetailService)authentication.getPrincipal();

        return UUID.randomUUID().toString();
    }
}
