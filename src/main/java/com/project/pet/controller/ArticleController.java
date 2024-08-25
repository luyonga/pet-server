package com.project.pet.controller;

import com.project.pet.base.domain.RecordCmd;
import com.project.pet.domain.Article;
import com.project.pet.domain.Response;
import com.project.pet.domain.vo.ArticleVO;
import com.project.pet.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @PostMapping("get")
    public Article getById(@RequestBody RecordCmd recordCmd) {
        return articleService.getById(recordCmd.getId());
    }

    @PostMapping("list")
    public Response<List<Article>> list(@RequestBody RecordCmd recordCmd) {
        return articleService.list(recordCmd.getId());
    }

    @PostMapping("save")
    public Response<Article> save(@RequestBody ArticleVO articleVo) {
        return articleService.saveEntity(articleVo);
    }

    @PostMapping("delete")
    public Response<Boolean> delete(@RequestBody RecordCmd recordCmd) {
        return articleService.deleteEntity(recordCmd.getId());
    }
}