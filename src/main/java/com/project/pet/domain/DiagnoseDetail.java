package com.project.pet.domain;

import lombok.Data;

/**
 * 诊断
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
public class DiagnoseDetail {
    private String id;
    private String diagnoseId;
    private String questionTemplateDetailId;
    private String questionId;
    private String answerId;
    private String answerDescription;
}
