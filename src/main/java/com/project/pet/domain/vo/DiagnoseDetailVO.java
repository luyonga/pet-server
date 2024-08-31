package com.project.pet.domain.vo;

import javax.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class DiagnoseDetailVO {
    private String id;
    @NotBlank(message = "诊断不能为空")
    private String diagnoseId;
    @NotBlank(message = "问题不能为空")
    private String questionId;
    private String answerId;
    private String answerDescription;
}
