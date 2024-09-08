package com.project.pet.domain;

import com.baomidou.mybatisplus.extension.activerecord.Model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class TemplateQuestionRelation  extends Model {
    private String id;
    private String templateId;
    private String templateDetailId;
    private String questionId;
}
