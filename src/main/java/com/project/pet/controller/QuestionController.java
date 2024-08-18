package com.project.pet.controller;

import com.project.pet.base.domain.RecordCmd;
import com.project.pet.domain.Question;
import com.project.pet.domain.Response;
import com.project.pet.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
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

    @PostMapping("get")
    public Question getById(@RequestBody RecordCmd recordCmd) {
        return questionService.getById(recordCmd.getId());
    }

    @PostMapping("save")
    public Response<Question> save(@RequestBody Question question) {
        return questionService.saveEntity(question);
    }

    @PostMapping("delete")
    public Response<Boolean> delete(@RequestBody RecordCmd recordCmd) {
        return questionService.deleteEntity(recordCmd.getId());
    }
}