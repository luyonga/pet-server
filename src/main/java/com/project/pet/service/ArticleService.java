package com.project.pet.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.project.pet.domain.Article;
import com.project.pet.domain.Response;

/**
 * 文章服务接口
 *
 * @Author 邹强
 * @Date 2024/7/23
 * @Version 1.0.0
 */
public interface ArticleService extends IService<Article> {

    Response<Article> saveEntity(Article article);

    Response<Boolean> deleteEntity(String id);
}
