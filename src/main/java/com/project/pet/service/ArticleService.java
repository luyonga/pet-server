package com.project.pet.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.Article;
import com.project.pet.domain.Question;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.domain.vo.ArticleVO;
import com.project.pet.mapper.ArticleMapper;
import lombok.extern.slf4j.Slf4j;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 问题服务
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
@Service
@Slf4j
public class ArticleService extends ServiceImpl<ArticleMapper, Article> {

    public Response<Page<Article>> list(ArticleVO articleVO) {
        Response<Page<Article>> response = ResponseFactory.success();
        QueryWrapper<Article> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(articleVO.getTitle()), Article::getTitle, articleVO.getTitle());
        Page<Article> page = new Page<>(articleVO.getPageIndex(), articleVO.getPageSize(), false);
        this.getBaseMapper().selectPage(page, queryWrapper);
        response.setData(page);
        return response;
    }

    public Response<Article> get(String id) {
        Response<Article> response = ResponseFactory.success();
        try {
            Article article = this.getById(id);
            response.setData(article);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }

    /**
     * 创建
     *
     * @param articleVo
     * @return
     */
    public Response<Article> saveEntity(ArticleVO articleVo) {
        Response<Article> response = ResponseFactory.success();
        try {
            Article article = new Article();
            BeanUtils.copyProperties(articleVo, article);
            boolean created = this.save(article);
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
