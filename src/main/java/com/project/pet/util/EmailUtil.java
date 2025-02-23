package com.project.pet.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * 邮件工具
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Slf4j
@Component
public class EmailUtil {

    @Resource
    private JavaMailSender javamailSender;

    @Value("${spring.mail.username}")
    private String from;

    /**
     * 发送文本邮件
     *
     * @param subject
     * @param content
     * @param to
     * @return
     */
    public boolean sendSimpleMail(String subject, String content, List<String> to) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(from);
            message.setSubject(subject);
            message.setText(content);
            message.setTo(to.toArray(new String[to.size()]));
            javamailSender.send(message);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }

        return true;
    }
}
