package com.project.pet.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.auth.config.JwtUtil;
import com.project.pet.auth.domain.LoginDto;
import com.project.pet.auth.domain.PetUserDetail;
import com.project.pet.domain.User;
import com.project.pet.mapper.UserMapper;
import com.project.pet.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * 用户
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    public User getUserByUsername(String username) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(User::getUsername, username);
        return getOne(queryWrapper);
    }

    /**
     * 登录方法
     *
     * @param username
     * @param password
     * @return
     */
    @Override
    public String login(String username, String password) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username, password);

        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        if(authenticate == null){
            return "用户名或密码错误";
        }
        // 获取返回的用户信息
        Object principal = authenticate.getPrincipal();

        PetUserDetail userDetail=(PetUserDetail) principal;
        // 使用Jwt生成token，并将用户的id传入

        return jwtUtil.generateToken(userDetail.getUser().getUsername());
    }

    @Override
    public String register(LoginDto loginDto) {
        User user = new User();
        user.setId(UUID.randomUUID().toString());
        user.setUsername(loginDto.getUsername());
        user.setPassword(passwordEncoder.encode(loginDto.getPassword()));
        save(user);

        return "success";
    }
}
