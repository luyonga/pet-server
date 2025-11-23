package com.project.pet.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 问题
 *
 * @Author AI Assistant
 * @Date 2024
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class Question extends Model<Question> {
    
    /**
     * 主键ID，自增
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    /**
     * 题目编码，与创建时的id相同
     */
    private Long code;
    
    /**
     * 版本号
     */
    private Integer version;
    
    /**
     * 是否最新版本
     */
    @TableField("is_latest")
    private Boolean isLatest;
    
    /**
     * 题目名称
     */
    private String title;
    
    /**
     * 题型（选择题：SELECT，问答题：Q&A）
     */
    private String type;
    
    /**
     * 选项，JSON格式存储，包含答案id和答案内容
     */
    private String options;
    
    /**
     * 正确答案，可为空
     */
    @TableField("correct_answer")
    private String correctAnswer;
}
