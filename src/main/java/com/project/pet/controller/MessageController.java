package com.project.pet.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.pet.domain.Message;
import com.project.pet.domain.Response;
import com.project.pet.domain.vo.MessageVO;
import com.project.pet.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 消息
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@RestController
@RequestMapping("/pet/message")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @PostMapping("list")
    public Response<Page<Message>> find(@RequestBody MessageVO messageVO) {
        return messageService.findAllMessages(messageVO);
    }
}
