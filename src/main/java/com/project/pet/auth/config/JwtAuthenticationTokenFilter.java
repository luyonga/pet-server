package com.project.pet.auth.config;

import com.project.pet.domain.User;
import com.project.pet.service.UserService;
import com.project.pet.auth.wx.WxLoginService;
import com.project.pet.auth.wx.domain.MiniProgramAuthentication;
import com.project.pet.auth.wx.domain.MiniProgramUserInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * JWT身份验证过滤器 - 支持小程序和用户名密码登录
 */
@Component
@Slf4j
public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private WxLoginService wxLoginService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 获取请求头中的token（支持两种方式）
        String token = getTokenFromRequest(request);

        // 如果token为空直接放行
        if (StringUtils.isBlank(token)) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            // 验证token有效性
            if (jwtUtil.isTokenValid(token)) {
                String username = jwtUtil.getUsernameFromToken(token);
                User user = userService.getUserByUsername(username);

                // 创建Authentication对象并设置到SecurityContext
                Authentication authentication = new UsernamePasswordAuthenticationToken(
                        user, null, null);
                SecurityContextHolder.getContext().setAuthentication(authentication);

                filterChain.doFilter(request, response);
                return;
            }

            // 获取登录类型
            String loginType = jwtUtil.getLoginTypeFromToken(token);

            if ("miniprogram".equals(loginType)) {
                // 小程序登录处理
                handleMiniProgramAuthentication(token, request);
            } else {
                // 用户名密码登录处理（原有逻辑）
                handleUsernamePasswordAuthentication(token, request);
            }

        } catch (Exception e) {
            logger.error("JWT认证处理异常", e);
        }

        filterChain.doFilter(request, response);
    }

    /**
     * 从请求中获取token（支持多种方式）
     */
    private String getTokenFromRequest(HttpServletRequest request) {
        // 1. 从Authorization头获取（Bearer token）
        String authHeader = request.getHeader("Authorization");
        if (StringUtils.isNotBlank(authHeader) && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }

        // 2. 从自定义token头获取（原有方式）
        String tokenHeader = request.getHeader("token");
        if (StringUtils.isNotBlank(tokenHeader)) {
            return tokenHeader;
        }

        // 3. 从参数中获取
        String tokenParam = request.getParameter("token");
        if (StringUtils.isNotBlank(tokenParam)) {
            return tokenParam;
        }

        return null;
    }

    /**
     * 处理用户名密码登录认证
     */
    private void handleUsernamePasswordAuthentication(String token, HttpServletRequest request) {
        // 解析JWT中的username
        String username = jwtUtil.getUsernameFromToken(token);
        if (StringUtils.isBlank(username)) {
            return;
        }

        // 获取用户信息
        User user = userService.getUserByUsername(username);
        if (user == null) {
            return;
        }

        // 设置认证信息
        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(user, null, null);
        authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authenticationToken);

        // 将验证信息存入request属性，供后续使用
        request.setAttribute("verifiedToken", token);
        request.setAttribute("loginType", "password");
        request.setAttribute("username", username);
        request.setAttribute("userId", user.getId());
    }

    /**
     * 处理小程序登录认证
     */
    private void handleMiniProgramAuthentication(String token, HttpServletRequest request) {
        // 从JWT中获取openid
        String openid = jwtUtil.getOpenidFromToken(token);
        if (StringUtils.isBlank(openid)) {
            return;
        }

        // 验证Redis中是否存在session（增强安全性）
        if (!wxLoginService.hasSessionInRedis(token)) {
            return;
        }

        // 验证openid一致性
        String openidFromRedis = wxLoginService.getOpenidFromRedis(token);
        if (!openid.equals(openidFromRedis)) {
            return;
        }

        // 创建小程序用户认证对象
        MiniProgramUserInfo userInfo = new MiniProgramUserInfo();
        userInfo.setOpenid(openid);
        userInfo.setLoginType("miniprogram");

        // 尝试获取并设置用户ID（如果用户已绑定系统账号）
        try {
            User user = userService.getOrCreateUserByOpenid(openid);
            if (user != null) {
                userInfo.setUserId(user.getId());
                userInfo.setUsername(user.getUsername());
            }
        } catch (Exception e) {
            log.debug("未找到绑定用户, openid: {}", openid);
        }

        // 设置认证信息
        MiniProgramAuthentication authentication = new MiniProgramAuthentication(userInfo);
        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 将验证信息存入request属性
        request.setAttribute("verifiedToken", token);
        request.setAttribute("loginType", "miniprogram");
        request.setAttribute("openid", openid);
        if (userInfo.getUserId() != null) {
            request.setAttribute("userId", userInfo.getUserId());
        }
    }

}