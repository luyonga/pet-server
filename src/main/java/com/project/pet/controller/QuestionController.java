package com.project.pet.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.pet.base.domain.RecordCmd;
import com.project.pet.domain.Question;
import com.project.pet.domain.QuestionTemplate;
import com.project.pet.domain.Response;
import com.project.pet.domain.query.QuestionQuery;
import com.project.pet.domain.vo.QuestionInfoVO;
import com.project.pet.domain.vo.QuestionTemplateVO;
import com.project.pet.domain.vo.QuestionVO;
import com.project.pet.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 问题
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
@RestController
@RequestMapping("/pet/question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @PostMapping("list")
    public Response<Page<Question>> find(@RequestBody QuestionVO questionVO) {
        return questionService.list(questionVO);
    }

    @PostMapping("get")
    public Response<Question> getById(@RequestBody RecordCmd recordCmd) {
        return questionService.get(recordCmd.getId());
    }

    @PostMapping("save")
    public Response<Question> save(@RequestBody @Validated QuestionVO questionVO) {
        return questionService.saveEntity(questionVO);
    }

    @PostMapping("saveInfo")
    public Response<Question> saveInfo(@RequestBody @Validated QuestionInfoVO questionInfoVO) {
        return questionService.saveInfo(questionInfoVO);
    }

    @PostMapping("delete")
    public Response<Boolean> delete(@RequestBody RecordCmd recordCmd) {
        return questionService.deleteEntity(recordCmd.getId());
    }
}