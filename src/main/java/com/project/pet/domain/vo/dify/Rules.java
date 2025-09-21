package com.project.pet.domain.vo.dify;

import lombok.Data;

import java.util.List;

@Data
public class Rules {
    private Segmentation segmentation;
    private List<PreProcessingRule> preProcessingRules;
}