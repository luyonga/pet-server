package com.project.pet.domain.vo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.util.List;

/**
 * 问题模板分组信息
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
public class QuestionTemplateDetailGroupVO {
    @NotBlank(message = "问题模板ID不能为空")
    private String questionTemplateId;
    @NotNull(message = "分组序号不能为空")
    @PositiveOrZero(message = "分组序号不能小于0")
    private Integer groupIndex;
    private String group;
    private List<QuestionTemplateDetailVO> questionTemplateDetailList;
    private Boolean hasNextGroup;
}
