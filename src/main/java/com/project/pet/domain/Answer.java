package com.project.pet.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 问题答案
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
public class Answer {
    private String id;
    private String questionId;
    private String description;
    @TableField("`index`")
    private Integer index;
}
