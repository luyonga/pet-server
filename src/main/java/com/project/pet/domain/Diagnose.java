package com.project.pet.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.extension.handlers.Fastjson2TypeHandler;
import com.project.pet.domain.ext.DiagnoseItem;
import com.project.pet.domain.ext.QuestionGroup;
import lombok.Data;

import java.util.List;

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
    @TableField(typeHandler = Fastjson2TypeHandler.class)
    private List<DiagnoseItem> items;

}
