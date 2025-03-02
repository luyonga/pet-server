package com.project.pet.service;

import cn.hutool.extra.mail.MailUtil;
import com.project.pet.base.redis.lock.VLock;
import com.project.pet.base.redis.service.RedissonLockService;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.util.EmailUtil;
import jodd.util.ArraysUtil;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;

/**
 * 邮件验证码服务
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Service
public class MailCaptchaServiceImpl {

    private static final Logger log = LoggerFactory.getLogger(MailCaptchaServiceImpl.class);
    @Autowired
    private RedisService redisService;
    @Autowired
    private RedissonLockService redissonLockService;
    @Autowired
    private EmailUtil emailUtil;

    private static final String CAPTCHA_KEY = "pet:captcha:";

    /**
     * 发送验证码
     *
     * @param email
     * @return
     */
    public Response<String> sendCaptcha(String email) {
        Response<String> response = ResponseFactory.error(null);
        boolean sended = sendMailCaptcha(email);
        if (sended) {
            response = ResponseFactory.success(null);
        }
        return response;
    }

    private boolean sendMailCaptcha(String email) {
        boolean send = false;
        VLock lock = redissonLockService.tryLock(email);

        if (lock == null) {
            return send;
        }
        try (lock) {
            String captcha = RandomStringUtils.randomNumeric(6);
            redisService.setWithExpire(CAPTCHA_KEY + email, captcha, 60);
            send = emailUtil.sendSimpleMail("华文唯智", "【华文唯智】尊敬的用户，您的邮箱验证码为: " + captcha + "（有效期1分钟），请勿泄露给他人，如本人操作请忽略。", Collections.singletonList(email));
        } catch (Exception e) {
            log.error(e.getMessage());
            send = false;
        }

        return send;
    }

    /**
     * 验证验证码
     *
     * @param email
     * @param captcha
     * @return
     */
    public boolean validateCaptcha(String email, String captcha) {
        boolean pass = false;
        VLock lock = redissonLockService.tryLock(email);

        if (lock == null) {
            return pass;
        }
        try (lock) {
            String saveCaptcha = redisService.get(CAPTCHA_KEY + email);
            if (StringUtils.equals(saveCaptcha, captcha)) {
                pass = true;
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            pass = false;
        }

        return pass;
    }
}
