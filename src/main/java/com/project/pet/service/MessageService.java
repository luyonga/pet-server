package com.project.pet.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.*;
import com.project.pet.domain.vo.AnswerVO;
import com.project.pet.domain.vo.MessageVO;
import com.project.pet.domain.vo.QuestionInfoVO;
import com.project.pet.domain.vo.QuestionVO;
import com.project.pet.mapper.MessageMapper;
import com.project.pet.mapper.QuestionMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 消息服务接口
 *
 * @Author 邹强
 * @Date 2025/3/1
 * @Version 1.0.0
 */
@Service
@Slf4j
public class MessageService extends ServiceImpl<MessageMapper, Message> {

    /**
     * 获取当前用户的所有消息
     *
     * @param messageVO
     * @return
     */
    public Response<Page<Message>> findAllMessages(MessageVO messageVO) {
        Response<Page<Message>> response = ResponseFactory.success();

        try {
            User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            QueryWrapper<Message> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(Message::getToUser, user.getUsername())
                    .orderByDesc(Message::getCreated)
                    .orderByDesc(Message::isViewed);
            Page<Message> page = new Page<>(messageVO.getPageIndex(), messageVO.getPageSize(), false);
            this.getBaseMapper().selectPage(page, queryWrapper);
            response.setData(page);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    public Response<Message> get(String id) {
        Response<Message> response = ResponseFactory.success();
        try {
            Message message = this.getById(id);
            response.setData(message);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }

    /**
     * 保存消息
     *
     * @param messageVO
     * @return
     */
    @Transactional
    public Response<Question> saveEntity(MessageVO messageVO) {
        Response<Question> response = ResponseFactory.success();
        try {
            Message message = new Message();
            BeanUtils.copyProperties(messageVO, message);
            message.setViewed(false);
            this.save(message);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(null);
        }
        return response;
    }

    /**
     * 删除
     *
     * @param ids
     * @return
     */
    public Response<Boolean> deleteEntity(List<String> ids) {
        Response<Boolean> response = ResponseFactory.success(Boolean.TRUE);
        try {
            this.getBaseMapper().deleteByIds(ids);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(Boolean.FALSE);
        }
        return response;
    }
}
