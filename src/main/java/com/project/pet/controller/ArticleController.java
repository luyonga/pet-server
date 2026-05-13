package com.project.pet.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.pet.base.domain.RecordCmd;
import com.project.pet.domain.Article;
import com.project.pet.domain.ArticleAttachment;
import com.project.pet.domain.ImageResponse;
import com.project.pet.domain.Response;
import com.project.pet.domain.vo.ArticleVO;
import com.project.pet.service.ArticleAttachmentService;
import com.project.pet.service.ArticleService;
import com.project.pet.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 文章
 *
 * @Author 邹强
 * @Date 2024/7/24
 * @Version 1.0.0
 */
@RestController
@RequestMapping("/pet/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;
    @Autowired
    private ImageService imageService;
    @Autowired
    private ArticleAttachmentService articleAttachmentService;

    @PostMapping("get")
    public Response<Article> getById(@RequestBody RecordCmd recordCmd) {
        return articleService.get(recordCmd.getId());
    }

    @PostMapping("list")
    public Response<Page<Article>> find(@RequestBody ArticleVO articleVO) {
        return articleService.find(articleVO);
    }

    @PostMapping("save")
    public Response<Article> save(@RequestBody ArticleVO articleVo) {
        return articleService.saveEntity(articleVo);
    }

    @PostMapping("delete")
    public Response<Boolean> delete(@RequestBody RecordCmd recordCmd) {
        return articleService.deleteEntity(recordCmd.getId());
    }

    @PostMapping("imageUpload")
    public ImageResponse imageUpload(@RequestParam("file") MultipartFile file) {
        return imageService.uploadImage(file);
    }

    /**
     * 管理端：某篇文章下全部视频/课件元数据
     */
    @PostMapping("kbAttachment/list")
    public Response<List<ArticleAttachment>> kbAttachmentList(@RequestBody RecordCmd recordCmd) {
        return articleAttachmentService.listAll(recordCmd.getId());
    }

    /**
     * 管理端：上传教学视频或课件文件
     */
    @PostMapping("kbAttachment/upload")
    public Response<ArticleAttachment> kbAttachmentUpload(@RequestParam("articleId") String articleId,
                                                          @RequestParam("type") String type,
                                                          @RequestParam(value = "title", required = false) String title,
                                                          @RequestParam("file") MultipartFile file) {
        Article article = articleService.getById(articleId);
        return articleAttachmentService.upload(article, file, type, title);
    }

    /**
     * 管理端：删除一条附件记录及磁盘文件
     */
    @PostMapping("kbAttachment/delete")
    public Response<Boolean> kbAttachmentDelete(@RequestBody RecordCmd recordCmd) {
        return articleAttachmentService.deleteById(recordCmd.getId());
    }

    @PostMapping("addLikes")
    public Response<Boolean> addLike(@RequestBody RecordCmd recordCmd) {
        return articleService.addLikes(recordCmd.getId());
    }

    @PostMapping("subLikes")
    public Response<Boolean> subLike(@RequestBody RecordCmd recordCmd) {
        return articleService.subLikes(recordCmd.getId());
    }

    @PostMapping("addDislike")
    public Response<Boolean> addDislike(@RequestBody RecordCmd recordCmd) {
        return articleService.addDislikes(recordCmd.getId());
    }

    @PostMapping("subDislike")
    public Response<Boolean> subDislike(@RequestBody RecordCmd recordCmd) {
        return articleService.subDislikes(recordCmd.getId());
    }
}