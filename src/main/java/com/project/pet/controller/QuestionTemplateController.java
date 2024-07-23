package com.project.pet.controller;

import com.project.pet.base.domain.RecordCmd;
import com.project.pet.domain.Question;
import com.project.pet.domain.QuestionTemplate;
import com.project.pet.domain.Response;
import com.project.pet.service.QuestionService;
import com.project.pet.service.QuestionTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 问题模板
 *
 * @Author 邹强
 * @Date 2024/7/24
 * @Version 1.0.0
 */
@RestController
@RequestMapping("/pet/questionTemplate")
public class QuestionTemplateController {

    @Autowired
    private QuestionTemplateService questionTemplateService;

    @PostMapping("get")
    public QuestionTemplate getById(@RequestBody RecordCmd recordCmd) {
        return questionTemplateService.getById(recordCmd.getId());
    }

    @PostMapping("save")
    public Response<QuestionTemplate> save(@RequestBody QuestionTemplate questionTemplate) {
        return questionTemplateService.saveEntity(questionTemplate);
    }

    @PostMapping("delete")
    public Response<Boolean> delete(@RequestBody RecordCmd recordCmd) {
        return questionTemplateService.deleteEntity(recordCmd.getId());
    }
}