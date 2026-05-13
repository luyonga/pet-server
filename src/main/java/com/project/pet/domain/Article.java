package com.project.pet.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.Date;
import java.util.List;

/**
 * 文章
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class Article extends Model {
    private String id;
    private String code;
    private String name;
    private String title;
    private String category;
    private String cover;
    private String content;
    private String author;
    @TableField(value = "create_time")
    private Date createTime;
    private String tag;
    private Long length;
    private Long clickTimes;
    private Long readTimes;
    private Long likes;
    private Long dislike;
    private String qrCode;

    @TableField(exist = false)
    private List<ArticleAttachment> kbVideos;

    @TableField(exist = false)
    private List<ArticleAttachment> kbCoursewares;

    @TableField(exist = false)
    private Long videoCount;

    @TableField(exist = false)
    private Long coursewareCount;
}
