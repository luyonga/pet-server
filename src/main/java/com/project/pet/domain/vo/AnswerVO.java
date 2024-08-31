package com.project.pet.domain.vo;

import javax.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 答案视图
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class AnswerVO {
    private String id;
    private String questionId;
    @NotBlank(message = "答案不能为空")
    private String description;
    private Integer index;
}
