package com.project.pet.domain.ext;

import lombok.Data;

import java.util.List;

@Data
public class QuestionGroup {
    private String name;
    private List<Long> questionCodes;
}
