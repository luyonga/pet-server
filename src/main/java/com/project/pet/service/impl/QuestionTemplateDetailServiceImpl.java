package com.project.pet.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.QuestionTemplateDetail;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.mapper.QuestionTemplateDetailMapper;
import com.project.pet.service.QuestionTemplateDetailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 问题模板明细服务接口
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
@Service
@Slf4j
public class QuestionTemplateDetailServiceImpl extends ServiceImpl<QuestionTemplateDetailMapper, QuestionTemplateDetail> implements QuestionTemplateDetailService {

    /**
     * 创建
     *
     * @param questionTemplateDetail
     * @return response
     */
    public Response<QuestionTemplateDetail> saveEntity(QuestionTemplateDetail questionTemplateDetail) {
        Response<QuestionTemplateDetail> response = ResponseFactory.success(questionTemplateDetail);
        try {
            boolean created = this.save(questionTemplateDetail);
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
     * @return response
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

    /**
     * 查询列表
     *
     * @return response
     */
    @Override
    public Response<List<QuestionTemplateDetail>> findEntities() {
        List<QuestionTemplateDetail> list = new ArrayList<>();
        Response<List<QuestionTemplateDetail>> response = new Response<>(list);
        QueryWrapper<QuestionTemplateDetail> queryWrapper = new QueryWrapper<>();
        try {
            list = this.getBaseMapper().selectList(queryWrapper);
            response.setData(list);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(new ArrayList<>());
        }

        return response;
    }
}
