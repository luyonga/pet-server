package com.project.pet.domain.vo;

import java.util.List;

import javax.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 问题视图
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class QuestionVO extends PageQry {
    private String id;
    @NotBlank(message = "问题标题不能为空")
    private String title;
    @NotBlank(message = "问题描述不能为空")
    private String description;
    @NotBlank(message = "问题类型不能为空")
    private String type;
    private String checkedAnswer;
    private List<AnswerVO> answers;
}
