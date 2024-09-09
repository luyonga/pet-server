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
public class Diagnose {
    private String id;
    private String name;
    private String questionTemplateId;
    private String userId;
}
