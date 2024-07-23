package com.project.pet.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.project.pet.domain.Question;
import com.project.pet.domain.Response;

/**
 * 问题服务
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
public interface QuestionService extends IService<Question> {

    Response<Question> saveEntity(Question question);

    Response<Boolean> deleteEntity(String id);
}
