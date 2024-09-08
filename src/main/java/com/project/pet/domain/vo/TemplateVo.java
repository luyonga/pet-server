package com.project.pet.domain.vo;

import java.util.List;

import lombok.Data;

@Data
public class TemplateVo {
    private String questionTemplateId;
    private String group;
    private int groupIndex;
    private List<QuestionVO> questions;
}
