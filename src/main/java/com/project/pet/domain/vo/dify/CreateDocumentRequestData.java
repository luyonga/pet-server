package com.project.pet.domain.vo.dify;

import lombok.Data;

@Data
public class CreateDocumentRequestData {
    private String indexingTechnique;
    private ProcessRule processRule;

}