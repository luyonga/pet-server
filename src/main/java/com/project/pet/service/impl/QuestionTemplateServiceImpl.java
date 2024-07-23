package com.project.pet.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.QuestionTemplate;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.mapper.QuestionTemplateMapper;
import com.project.pet.service.QuestionTemplateService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 问题模板服务接口
 *
 * @Author 邹强
 * @Date 2024/7/24
 * @Version 1.0.0
 */
@Service
@Slf4j
public class QuestionTemplateServiceImpl extends ServiceImpl<QuestionTemplateMapper, QuestionTemplate> implements QuestionTemplateService {

    /**
     * 创建
     *
     * @param questionTemplate
     * @return
     */
    public Response<QuestionTemplate> saveEntity(QuestionTemplate questionTemplate) {
        Response<QuestionTemplate> response = ResponseFactory.success(questionTemplate);
        try {
            boolean created = this.save(questionTemplate);
            if (!created) {
                response = ResponseFactory.error(null);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(null);
        }
        return response;
    }

    /**
     * 删除
     *
     * @param id
     * @return
     */
    public Response<Boolean> deleteEntity(String id) {
        Response<Boolean> response = ResponseFactory.success(Boolean.TRUE);
        try {
            this.getBaseMapper().deleteById(id);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(Boolean.FALSE);
        }

        return response;
    }
}
