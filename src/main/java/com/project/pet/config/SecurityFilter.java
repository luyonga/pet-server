package com.project.pet.config;

/**
 * 登录
 *
 * @Author 邹强
 * @Date 2024/7/8
 * @Version 1.0.0
 */
//@Configuration
public class SecurityFilter {

    /**
     * 登录过滤器
     *
     * @param httpSecurity
     * @return
     * @throws Exception
     */
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
//        httpSecurity.authorizeHttpRequests(it ->
//                // 开放登录路径
//                it.requestMatchers("/**").permitAll()
//                        .anyRequest().authenticated()
//        );
////        httpSecurity.formLogin(form ->
////                // 跳转登录
////                form.loginPage("/pet/login")
////                        .loginProcessingUrl("/pet/login")
////                        .defaultSuccessUrl("/pet/question/test")
////                );
//
//        return httpSecurity.build();
//    }
}
