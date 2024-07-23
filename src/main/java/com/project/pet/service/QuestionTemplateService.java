package com.project.pet.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.project.pet.domain.QuestionTemplate;
import com.project.pet.domain.Response;

/**
 * 问题模板服务接口
 *
 * @Author 邹强
 * @Date 2024/7/24
 * @Version 1.0.0
 */
public interface QuestionTemplateService extends IService<QuestionTemplate> {

    Response<QuestionTemplate> saveEntity(QuestionTemplate questionTemplate);

    Response<Boolean> deleteEntity(String id);
}
