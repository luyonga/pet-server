package com.project.pet.domain.vo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 问题模板视图
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
public class QuestionTemplateVO extends PageQry {
    private String id;
    @NotBlank(message = "分类不能为空")
    private String category;
    @NotBlank(message = "大纲不能为空")
    private String outline;
    @NotBlank(message = "目标类型不能为空")
    private String type;
    private Integer questionNum;
}
