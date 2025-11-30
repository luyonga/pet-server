package com.project.pet.domain.vo;

import javax.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 问题模板视图
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class QuestionTemplatePageQry extends PageQry {
    private Long id;
    @NotBlank(message = "分类不能为空")
    private String category;
    @NotBlank(message = "目标类型不能为空")
    private String type;
}
