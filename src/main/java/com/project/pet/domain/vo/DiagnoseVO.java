package com.project.pet.domain.vo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 诊断服务
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
public class DiagnoseVO {
    private String id;
    @NotBlank(message = "问题模板不能为空")
    private String questionTemplateId;
    private String userId;
}
