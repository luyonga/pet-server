package com.project.pet.domain.vo;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * 批量诊断明细
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class BatchDiagnoseVO {
    private String diagnoseId;
    @NotBlank(message = "问题模板不能为空")
    private String questionTemplateId;
    private String diagnoseName;
    private List<DiagnoseDetailVO> diagnoseDetails;
}
