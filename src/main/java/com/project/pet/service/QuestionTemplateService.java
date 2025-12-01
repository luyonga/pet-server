package com.project.pet.service;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.QuestionTemplate;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.domain.vo.PageData;
import com.project.pet.domain.vo.QuestionTemplatePageQry;
import com.project.pet.mapper.QuestionTemplateMapper;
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
public class QuestionTemplateService extends ServiceImpl<QuestionTemplateMapper, QuestionTemplate> {

    /**
     * 根据ID查询
     *
     * @param id
     * @return
     */
    public QuestionTemplate get(Long id) {
        return this.getBaseMapper().selectById(id);
    }

    /**
     * 查询模板
     *
     * @return
     */
    public PageData<QuestionTemplate> find(QuestionTemplatePageQry req) {
        if(req.getType()!=null){
            if (!req.getType().equals("CAT") && !req.getType().equals("DOG")) {
                req.setType(null);
            }
        }
        Page<QuestionTemplate> page = new LambdaQueryChainWrapper<>(this.getBaseMapper())
                .like(StrUtil.isNotBlank(req.getCategory()), QuestionTemplate::getCategory, req.getCategory())
                .eq(StrUtil.isNotBlank(req.getType()), QuestionTemplate::getType, req.getType())
                .eq(req.getId() != null, QuestionTemplate::getId, req.getId())
                .page(req.toPage());
        return PageData.of( page);
    }

    /**
     * 创建
     *

     */
    public QuestionTemplate  saveEntity(QuestionTemplate req) {
        this.getBaseMapper().insertOrUpdate(req);
        return this.getBaseMapper().selectById(req.getId());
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
