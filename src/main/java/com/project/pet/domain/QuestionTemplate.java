package com.project.pet.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.baomidou.mybatisplus.extension.handlers.Fastjson2TypeHandler;
import com.project.pet.domain.ext.QuestionGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 问题模板
 *
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName(autoResultMap = true)
public class QuestionTemplate extends Model<QuestionTemplate> {

    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 模版名称
     */
    private String category;
    /**
     * 宠物类型
     */
    private String type;
    /**
     * 大纲
     */
    private String outline;

    /**
     * 问题组
     */
    @TableField(value = "question_groups",typeHandler = Fastjson2TypeHandler.class)
    private List<QuestionGroup> questionGroups;

}
