package com.project.pet.domain.vo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 答案视图
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
public class AnswerVO {
    private String id;
    private String questionId;
    @NotBlank(message = "答案不能为空")
    private String description;
    private Integer index;
}
