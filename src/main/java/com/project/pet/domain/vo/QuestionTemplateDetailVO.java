package com.project.pet.domain.vo;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 问题模板明细视图
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper=false)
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
    private List<QuestionVO> questions;
}
