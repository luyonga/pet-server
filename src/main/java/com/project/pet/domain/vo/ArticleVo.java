package com.project.pet.domain.vo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 文章视图
 *
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
public class ArticleVo {

    private int id;

    @NotBlank(message = "文章标题不能为空")
    private String title;

    @NotBlank(message = "文章正文不能为空")
    private String content;

    private String cover;

    @NotBlank(message = "文章分类不能为空")
    private String category;
}
