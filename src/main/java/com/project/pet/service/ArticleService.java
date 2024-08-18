package com.project.pet.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.project.pet.domain.Article;
import com.project.pet.domain.Response;
import com.project.pet.domain.vo.ArticleVo;

/**
 * 文章服务接口
 *
 * @Author 邹强
 * @Date 2024/7/23
 * @Version 1.0.0
 */
public interface ArticleService extends IService<Article> {

    Response<Article> saveEntity(ArticleVo articleVo);

    Response<Boolean> deleteEntity(String id);
}
