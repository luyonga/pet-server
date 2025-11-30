package com.project.pet.domain.ext;

import lombok.Data;

@Data
public class DiagnoseItem {
    private Long questionId;
    private Long questionCode;
    private String answer;
}
