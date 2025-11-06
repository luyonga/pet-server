package com.project.pet.controller;

import com.project.pet.base.domain.RecordCmd;
import com.project.pet.domain.QuestionTemplateDetail;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.domain.vo.QuestionTemplateDetailGroupVO;
import com.project.pet.domain.vo.QuestionTemplateDetailVO;
import com.project.pet.service.QuestionTemplateDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigInteger;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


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
    public Response<QuestionTemplateDetail> getById(@RequestBody RecordCmd recordCmd) {
        return questionTemplateDetailService.get(recordCmd.getId());
    }

    @PostMapping("getGroup")
    public Response<QuestionTemplateDetailGroupVO> getGroup(@RequestBody @Validated QuestionTemplateDetailGroupVO questionTemplateDetailGroupVO) {
        return questionTemplateDetailService.getGroupInfo(questionTemplateDetailGroupVO);
    }

    @GetMapping("templateInfo/{templateId}")
    public Response<List<QuestionTemplateDetailVO>> getTemplateInfo(@PathVariable String templateId) {
        return questionTemplateDetailService.getTemplateInfo(templateId);
    }
    

    @PostMapping("save")
    public Response<QuestionTemplateDetail> save(@RequestBody @Validated QuestionTemplateDetailVO questionTemplateDetailVO) {
        QuestionTemplateDetail questionTemplateDetail = questionTemplateDetailService.saveEntity(questionTemplateDetailVO);
        return ResponseFactory.success(questionTemplateDetail);
    }

    @PostMapping("batchSave/{templateId}")
    public Response<Boolean> batchSave(
            @PathVariable String templateId,
            @RequestBody List<QuestionTemplateDetailVO> questionTemplateDetailVOList) {
        questionTemplateDetailService.batchSave(templateId, questionTemplateDetailVOList);
        return ResponseFactory.success(true);
    }

    @PostMapping("delete")
    public Response<Boolean> delete(@RequestBody RecordCmd recordCmd) {
        return questionTemplateDetailService.deleteEntity(recordCmd.getId());
    }
}