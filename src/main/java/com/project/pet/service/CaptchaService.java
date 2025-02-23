package com.project.pet.service;

/**
 * 验证码接口
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
public interface CaptchaService {

    boolean sendCaptcha(String email);
}
