package com.project.pet.domain.vo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * 问题信息视图
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
public class QuestionInfoVO {

    @NotNull(message = "问题不能为空")
    @Valid
    private QuestionVO question;

    private String answerId;
    private String answerDescription;

    @Valid
    private List<AnswerVO> answers;
}
