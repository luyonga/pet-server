package com.project.pet.domain;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 基本情况
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
public class BasicInformation {
    private int id;
    private String diagnoseId;
    private String name;
    private String gender;
    private int age;
    private BigDecimal weight;
    private BigDecimal temperature;
    private BigDecimal pulse;
    private BigDecimal breathe;
    private String narrator;
}
