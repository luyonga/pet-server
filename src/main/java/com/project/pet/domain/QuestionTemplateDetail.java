package com.project.pet.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 问题模板明细
 *
 * @Author 邹强
 * @Date 2024/7/24
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class QuestionTemplateDetail extends Model {
    private String id;
    private String questionTemplateId;
    private Integer groupIndex;
    @TableField("`group`")
    private String group;
    @TableField("`index`")
    private Integer index;
    private String questionId;
}
