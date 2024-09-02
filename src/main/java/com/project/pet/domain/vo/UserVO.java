package com.project.pet.domain.vo;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class UserVO {
    private String id;
    private String username;
    private String password;
    private String name;
    private String headUrl;
    private String gender;
    private String email;
    private String phoneNo;
    private String status;
    private LocalDateTime loginTime;
}
