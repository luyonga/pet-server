package com.project.pet.domain;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.baomidou.mybatisplus.extension.handlers.Fastjson2TypeHandler;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.project.pet.domain.ext.DiagnoseItem;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 诊断实体类，用于表示一次诊断记录的相关信息。
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(autoResultMap = true)
@Accessors(chain = true)
public class Diagnose extends Model<Diagnose> {
    /**
     * 诊断记录唯一标识符
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 诊断名称
     */
    private String name;

    /**
     * 关联的问题模板ID，对应数据库列名为 question_template_id
     */
    @TableField("question_template_id")
    private String questionTemplateId;

    /**
     * 用户ID，标识该诊断记录所属的用户
     */
    @TableField("user_id")
    private String userId;

    /**
     * 诊断项列表，使用Fastjson2TypeHandler进行类型转换处理
     */
    @TableField(typeHandler = Fastjson2TypeHandler.class)
    private List<DiagnoseItem> items;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private String createTime;

    /**
     * 修改时间
     */
    @TableField(value = "update_time")
    private String updateTime;
}
