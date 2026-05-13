package com.project.pet.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 知识库文章附件（视频 / 课件）
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("article_attachment")
public class ArticleAttachment extends Model<ArticleAttachment> {

    public static final String TYPE_VIDEO = "VIDEO";
    public static final String TYPE_COURSEWARE = "COURSEWARE";

    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    @TableField("article_id")
    private String articleId;

    @TableField("attachment_type")
    private String attachmentType;

    private String title;

    @TableField("stored_path")
    private String storedPath;

    @TableField("original_name")
    private String originalName;

    @TableField("content_type")
    private String contentType;

    @TableField("file_size")
    private Long fileSize;

    @TableField("sort_order")
    private Integer sortOrder;

    @TableField("create_time")
    private Date createTime;

    /**
     * 前端播放地址（经 Vite 代理时为 /api/pet/files/kb/...）
     */
    @TableField(exist = false)
    private String publicUrl;
}
