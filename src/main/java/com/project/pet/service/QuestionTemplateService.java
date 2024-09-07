package com.project.pet.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.QuestionTemplate;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.domain.vo.QuestionTemplateVO;
import com.project.pet.mapper.QuestionTemplateMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 问题模板服务接口
 *
 * @Author 邹强
 * @Date 2024/7/24
 * @Version 1.0.0
 */
@Service
@Slf4j
public class QuestionTemplateService extends ServiceImpl<QuestionTemplateMapper, QuestionTemplate> {

    /**
     * 根据ID查询
     *
     * @param id
     * @return
     */
    public Response<QuestionTemplate> get(String id) {
        Response<QuestionTemplate> response = ResponseFactory.error();
        try {
            QuestionTemplate questionTemplate = this.getById(id);
            response.setData(questionTemplate);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }

    /**
     * 查询模板
     *
     * @return
     */
    public Response<Page<QuestionTemplate>> find(QuestionTemplateVO questionTemplateVO) {
        Response<Page<QuestionTemplate>> response = ResponseFactory.success();
        QueryWrapper<QuestionTemplate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(StringUtils.isNotBlank(questionTemplateVO.getCategory()), QuestionTemplate::getCategory, questionTemplateVO.getCategory())
                .eq(StringUtils.isNotBlank(questionTemplateVO.getType()), QuestionTemplate::getType, questionTemplateVO.getType())
                .like(StringUtils.isNotBlank(questionTemplateVO.getOutline()), QuestionTemplate::getOutline, questionTemplateVO.getOutline());
        Page<QuestionTemplate> page = new Page<>(questionTemplateVO.getPageIndex(), questionTemplateVO.getPageSize(), false);
        this.getBaseMapper().selectPage(page, queryWrapper);
        response.setData(page);
        return response;
    }

    /**
     * 创建
     *
     * @param questionTemplateVO
     * @return
     */
    public Response<QuestionTemplate> saveEntity(QuestionTemplateVO questionTemplateVO) {
        Response<QuestionTemplate> response = ResponseFactory.success();
        try {
            QuestionTemplate questionTemplate = new QuestionTemplate();
            BeanUtils.copyProperties(questionTemplateVO, questionTemplate);
            boolean created = this.saveOrUpdate(questionTemplate);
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
