package com.project.pet.controller;

import com.project.pet.base.domain.RecordCmd;
import com.project.pet.domain.Article;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.domain.User;
import com.project.pet.domain.vo.ArticleVO;
import com.project.pet.domain.vo.UserVO;
import com.project.pet.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 用户
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@RestController
@RequestMapping("/pet/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("get")
    public Response<User> getById(@RequestBody RecordCmd recordCmd) {
        return ResponseFactory.success(userService.getById(recordCmd.getId()));
    }

    @PostMapping("userInfo")
    public User userInfo(@RequestBody RecordCmd recordCmd) {
        return userService.getUserByUsername(recordCmd.getUsername());
    }
    

    @PostMapping("list")
    public Response<List<User>> list(@RequestBody UserVO userVO) {
        return userService.list(userVO);
    }

    @PostMapping("save")
    public Response<User> save(@RequestBody UserVO userVO) {
        return userService.saveEntity(userVO);
    }

    @PostMapping("delete")
    public Response<Boolean> delete(@RequestBody RecordCmd recordCmd) {
        return userService.deleteEntity(recordCmd.getId());
    }
}
