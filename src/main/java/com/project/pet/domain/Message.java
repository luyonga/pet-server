package com.project.pet.domain;

import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 消息
 *
 * @Author 邹强
 * @Date 2025/3/1
 * @Version 1.0.0
 */
@Data
@Accessors(chain = true)
public class Message {
    private Integer id;
    private String fromUser;
    private String toUser;
    private String title;
    private String content;
    private boolean viewed = false;
    private LocalDateTime created;
}
