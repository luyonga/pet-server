package com.project.pet.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.*;
import com.project.pet.domain.vo.ArticleVO;
import com.project.pet.mapper.ArticleMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Objects;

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

    private final ImageService imageService;
    private final ArticleAttachmentService articleAttachmentService;

    public ArticleService(ImageService imageService, ArticleAttachmentService articleAttachmentService) {
        this.imageService = imageService;
        this.articleAttachmentService = articleAttachmentService;
    }

    /**
     * 查询文章列表
     *
     * @param articleVO
     * @return
     */
    public Response<Page<Article>> find(ArticleVO articleVO) {
        Response<Page<Article>> response = ResponseFactory.success(null);

        try {
            QueryWrapper<Article> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .like(StringUtils.isNotBlank(articleVO.getTitle()), Article::getTitle, articleVO.getTitle())
                    .orderByDesc(Article::getCreateTime);
            Page<Article> page = new Page<>(articleVO.getPageIndex(), articleVO.getPageSize(), true);
            this.getBaseMapper().selectPage(page, queryWrapper);
            for (Article a : page.getRecords()) {
                fillMediaCounts(a);
            }
            response.setData(page);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(null);
        }

        return response;
    }

    /**
     * 获取文章并添加点击
     *
     * @param id
     * @return
     */
    public Response<Article> get(String id) {
        Response<Article> response = ResponseFactory.success();
        Article article = null;
        try {
            article = this.getById(id);
            if (article != null) {
                articleAttachmentService.attachMediaToArticle(article);
            }
            response.setData(article);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        } finally {
            if (article != null) {
                this.getBaseMapper().addClickTimes(article.getId());
            }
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
            Article article;
            if (StringUtils.isNotBlank(articleVo.getId())) {
                article = getById(articleVo.getId());
                if (Objects.nonNull(article)) {
                    BeanUtils.copyProperties(articleVo, article);
                }
            } else {
                article = new Article();
                BeanUtils.copyProperties(articleVo, article);
                article.setLength(0L);
                article.setClickTimes(0L);
                article.setReadTimes(0L);
                article.setLikes(0L);
                article.setDislike(0L);
            }
            boolean saved = this.saveOrUpdate(article);
            if (!saved) {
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
            Article article = this.getById(id);
            if (article == null) {
                response = ResponseFactory.error(Boolean.FALSE);
                return response;
            }
            articleAttachmentService.deleteAllForArticle(id);
            if (StringUtils.isNotBlank(article.getCover())) {
                imageService.removeImage(article.getCover());
            }
            this.getBaseMapper().deleteById(id);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(Boolean.FALSE);
        }

        return response;
    }

    private void fillMediaCounts(Article a) {
        if (a == null || StringUtils.isBlank(a.getId())) {
            return;
        }
        QueryWrapper<ArticleAttachment> qv = new QueryWrapper<>();
        qv.eq("article_id", a.getId()).eq("attachment_type", ArticleAttachment.TYPE_VIDEO);
        a.setVideoCount(articleAttachmentService.count(qv));
        QueryWrapper<ArticleAttachment> qc = new QueryWrapper<>();
        qc.eq("article_id", a.getId()).eq("attachment_type", ArticleAttachment.TYPE_COURSEWARE);
        a.setCoursewareCount(articleAttachmentService.count(qc));
    }

    /**
     * 点赞
     *
     * @param id
     * @return
     */
    public Response<Boolean> addLikes(String id) {
        return this.updateLikes(id, 1);
    }

    /**
     * 取消点赞
     *
     * @param id
     * @return
     */
    public Response<Boolean> subLikes(String id) {
        return this.updateLikes(id, -1);
    }

    /**
     * 更新点赞数
     *
     * @param id
     * @return
     */
    public Response<Boolean> updateLikes(String id, Integer num) {
        Response<Boolean> response = ResponseFactory.success();

        try {
            this.getBaseMapper().updateLikes(id, num);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(Boolean.FALSE);
        }

        return response;
    }

    /**
     * 点踩
     *
     * @param id
     * @return
     */
    public Response<Boolean> addDislikes(String id) {
        return this.updateDislikes(id, 1);
    }

    /**
     * 取消点踩
     *
     * @param id
     * @return
     */
    public Response<Boolean> subDislikes(String id) {
        return this.updateDislikes(id, -1);
    }

    /**
     * 更新点踩数
     *
     * @param id
     * @return
     */
    public Response<Boolean> updateDislikes(String id, Integer num) {
        Response<Boolean> response = ResponseFactory.success();

        try {
            this.getBaseMapper().updateDislike(id, num);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(Boolean.FALSE);
        }

        return response;
    }
}
