package com.project.pet.auth;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

/**
 * @Author 邹强
 * @Date 2024/7/26
 * @Version 1.0.0
 */
public interface AuthenticationProvider {

    // 执行认证,返回认证结果
    Authentication authenticate(Authentication authentication) throws AuthenticationException;

    // 判断是否支持当前的认证对象
    boolean supports(Class<?> authentication);
}
