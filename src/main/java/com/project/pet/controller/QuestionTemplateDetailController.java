package com.project.pet.controller;

import com.project.pet.base.domain.RecordCmd;
import com.project.pet.domain.QuestionTemplateDetail;
import com.project.pet.domain.Response;
import com.project.pet.service.QuestionTemplateDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 问题模板明细
 *
 * @Author 邹强
 * @Date 2024/7/24
 * @Version 1.0.0
 */
@RestController
@RequestMapping("/pet/questionTemplateDetail")
public class QuestionTemplateDetailController {

    @Autowired
    private QuestionTemplateDetailService questionTemplateDetailService;

    @PostMapping("get")
    public QuestionTemplateDetail getById(@RequestBody RecordCmd recordCmd) {
        return questionTemplateDetailService.getById(recordCmd.getId());
    }

    @PostMapping("save")
    public Response<QuestionTemplateDetail> save(@RequestBody QuestionTemplateDetail questionTemplateDetail) {
        return questionTemplateDetailService.saveEntity(questionTemplateDetail);
    }

    @PostMapping("delete")
    public Response<Boolean> delete(@RequestBody RecordCmd recordCmd) {
        return questionTemplateDetailService.deleteEntity(recordCmd.getId());
    }
}