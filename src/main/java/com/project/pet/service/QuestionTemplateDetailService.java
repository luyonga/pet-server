package com.project.pet.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.project.pet.domain.QuestionTemplateDetail;
import com.project.pet.domain.Response;

import java.util.List;

/**
 * 问题模板明细服务接口
 *
 * @Author 邹强
 * @Date 2024/7/24
 * @Version 1.0.0
 */
public interface QuestionTemplateDetailService extends IService<QuestionTemplateDetail> {

    Response<QuestionTemplateDetail> saveEntity(QuestionTemplateDetail questionTemplateDetail);

    Response<Boolean> deleteEntity(String id);

    Response<List<QuestionTemplateDetail>> findEntities();
}
