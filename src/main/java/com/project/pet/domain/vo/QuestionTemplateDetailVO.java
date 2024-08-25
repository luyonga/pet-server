package com.project.pet.domain.vo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 问题模板明细视图
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
public class QuestionTemplateDetailVO {
    private String id;
    @NotBlank(message = "问题模板不能为空")
    private String questionTemplateId;
    private Integer groupIndex;
    @NotBlank(message = "阶段不能为空")
    private String group;
    @NotBlank(message = "问题顺序不能为空")
    private Integer index;
    @NotNull
    @Valid
    private QuestionInfoVO questionInfo;
}
