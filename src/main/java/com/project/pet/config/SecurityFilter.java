package com.project.pet.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * 登录
 *
 * @Author 邹强
 * @Date 2024/7/8
 * @Version 1.0.0
 */
@Configuration
public class SecurityFilter {

    /**
     * 登录过滤器
     *
     * @param httpSecurity
     * @return
     * @throws Exception
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.authorizeHttpRequests(it ->
                // 开放登录路径
                it.requestMatchers("/pet/login").permitAll()
                        // 拦截其他所有
                        .anyRequest().authenticated()
        );
//        httpSecurity.formLogin(form ->
//                // 跳转登录
//                form.loginPage("/pet/login")
//                        .loginProcessingUrl("/pet/login")
//                        .defaultSuccessUrl("/pet/question/test")
//                );

        return httpSecurity.build();
    }
}
