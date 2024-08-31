package com.project.pet.domain.vo;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.PositiveOrZero;
import java.util.List;

/**
 * 问题模板分组信息
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class QuestionTemplateDetailGroupVO extends PageQry {
    @NotBlank(message = "问题模板ID不能为空")
    private String questionTemplateId;
    @PositiveOrZero(message = "分组序号不能小于0")
    private Integer groupIndex;
    private String group;
    private List<QuestionTemplateDetailVO> questionTemplateDetailList;
    private Boolean getDiagnose = Boolean.FALSE;
    private Boolean hasNextGroup;
}
