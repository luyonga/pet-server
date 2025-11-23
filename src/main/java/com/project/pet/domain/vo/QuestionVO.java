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
    private Long id;
    private Long code;
    private String title;
    private String description;
    private String type;
    private String checkedAnswer;
    private List<AnswerVO> answers;
}
