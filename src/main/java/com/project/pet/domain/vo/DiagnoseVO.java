package com.project.pet.domain.vo;

import javax.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 诊断服务
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class DiagnoseVO {
    private String id;
    @NotBlank(message = "问题模板不能为空")
    private String questionTemplateId;
    private String name;
    private String userId;
    private List<QuestionTemplateDetailVO> questionTemplateDetails;
}
