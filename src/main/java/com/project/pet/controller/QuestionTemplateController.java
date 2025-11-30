package com.project.pet.controller;

import com.project.pet.base.domain.RecordCmd;
import com.project.pet.domain.QuestionTemplate;
import com.project.pet.domain.Response;
import com.project.pet.domain.vo.PageData;
import com.project.pet.domain.vo.QuestionTemplatePageQry;
import com.project.pet.service.QuestionTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 问题模板
 *
 */
@RestController
@RequestMapping("/pet/questionTemplate")
public class QuestionTemplateController {

    @Autowired
    private QuestionTemplateService questionTemplateService;

    @PostMapping("find")
    public Response<PageData<QuestionTemplate>> find(@RequestBody QuestionTemplatePageQry questionTemplateVO) {
        PageData<QuestionTemplate> questionTemplatePageData = questionTemplateService.find(questionTemplateVO);
        return Response.success(questionTemplatePageData);
    }

    @PostMapping("get")
    public Response<QuestionTemplate> get(@RequestBody RecordCmd recordCmd) {
        QuestionTemplate questionTemplate = questionTemplateService.get(Long.valueOf(recordCmd.getId()));
        return Response.success(questionTemplate);
    }

    @PostMapping("save")
    public Response<QuestionTemplate> save(@RequestBody @Validated QuestionTemplate req) {
        QuestionTemplate questionTemplate = questionTemplateService.saveEntity(req);
        return Response.success(questionTemplate);
    }

    @PostMapping("delete")
    public Response<Boolean> delete(@RequestBody RecordCmd recordCmd) {
        return questionTemplateService.deleteEntity(recordCmd.getId());
    }
}