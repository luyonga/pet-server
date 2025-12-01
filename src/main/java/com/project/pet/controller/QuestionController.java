package com.project.pet.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.pet.base.domain.RecordCmd;
import com.project.pet.domain.Question;
import com.project.pet.domain.Response;
import com.project.pet.domain.vo.PageData;
import com.project.pet.domain.vo.QuestionVO;
import com.project.pet.service.QuestionService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 问题控制器
 *
 * @Author AI Assistant
 * @Date 2024
 * @Version 1.0.0
 */
@RestController
@RequestMapping("/pet/question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    /**
     * 分页查询题目列表
     */
    @PostMapping("list")
    public Response<PageData<Question>> find(@RequestBody QuestionVO questionVO) {
        PageData<Question> page = questionService.list(questionVO);
        return Response.success(page);
    }

    /**
     * 根据ID查询题目
     */
    @PostMapping("getById")
    public Response<Question> getById(@RequestBody RecordCmd recordCmd) {
        Question question = questionService.getById(Long.valueOf(recordCmd.getId()));
        return Response.success(question);
    }

    /**
     * 根据code查询最新版本的题目
     */
    @PostMapping("getLatestByCode")
    public Response<Question> getLatestByCode(@RequestBody RecordCmd recordCmd) {
        Question question = questionService.getLatestByCode(Long.valueOf(recordCmd.getId()));
        return Response.success(question);
    }

    /**
     * 查询题目的所有版本
     */
    @PostMapping("getAllVersionsByCode")
    public Response<List<Question>> getAllVersionsByCode(@RequestBody RecordCmd recordCmd) {
        List<Question> questions = questionService.getAllVersionsByCode(Long.valueOf(recordCmd.getId()));
        return Response.success(questions);
    }

    /**
     * 新增题目
     */
    @PostMapping("create")
    public Response<Question> create(@RequestBody @Validated Question question) {
        Question createdQuestion = questionService.create(question);
        return Response.success(createdQuestion);
    }

    /**
     * 更新题目（创建新版本）
     */
    @PostMapping("update")
    public Response<Question> update(@RequestBody @Validated Question question) {
        Question updatedQuestion = questionService.update(question);
        return Response.success(updatedQuestion);
    }

    /**
     * 删除题目
     */
    @PostMapping("delete")
    public Response<Boolean> delete(@RequestBody List<String> ids) {
        // 将String列表转换为Long列表
        List<Long> longIds = ids.stream().map(Long::valueOf).collect(java.util.stream.Collectors.toList());

        Boolean result = questionService.deleteByIds(longIds);
        return Response.success(result);
    }
}