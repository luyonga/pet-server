package com.project.pet.domain.vo;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;


@EqualsAndHashCode(callSuper = true)
@Data
public class MessageVO extends PageQry {
    private int id;
    private String fromUser;
    private String toUser;
    private String content;
    private boolean viewed;
    private LocalDateTime created;
}
