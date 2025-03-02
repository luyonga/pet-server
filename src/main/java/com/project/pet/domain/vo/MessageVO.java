package com.project.pet.domain.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
public class MessageVO extends PageQry {
    private int id;
    private String fromUser;
    private String toUser;
    private String content;
    private boolean viewed;
    private LocalDateTime created;
}
