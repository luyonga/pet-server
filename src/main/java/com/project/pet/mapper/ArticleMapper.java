package com.project.pet.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.pet.domain.Article;
import org.apache.ibatis.annotations.Mapper;

/**
 * ArticleMapper
 *
 * @Author 邹强
 * @Date 2024/7/24
 * @Version 1.0.0
 */
@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
}
