package com.project.pet.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.pet.domain.TemplateQuestionRelation;


@Mapper
public interface TemplateQuestionRelationMapper extends BaseMapper<TemplateQuestionRelation>  {
    List<TemplateQuestionRelation> queryTemplateQuestionRelation(String templateId);
}
