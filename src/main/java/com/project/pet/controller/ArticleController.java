package com.project.pet.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.pet.base.domain.RecordCmd;
import com.project.pet.domain.Article;
import com.project.pet.domain.ImageResponse;
import com.project.pet.domain.Response;
import com.project.pet.domain.vo.ArticleVO;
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

    @PostMapping("get")
    public Response<Article> getById(@RequestBody RecordCmd recordCmd) {
        return articleService.get(recordCmd.getId());
    }

    @PostMapping("list")
    public Response<Page<Article>> list(@RequestBody ArticleVO articleVO) {
        return articleService.list(articleVO);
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
}