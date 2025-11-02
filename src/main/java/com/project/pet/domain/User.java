package com.project.pet.domain;

import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 用户
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class User extends Model {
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

    private String openId;

}
