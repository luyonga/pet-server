package com.project.pet.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.*;
import com.project.pet.domain.vo.AnswerVO;
import com.project.pet.domain.vo.QuestionInfoVO;
import com.project.pet.domain.vo.QuestionVO;
import com.project.pet.mapper.QuestionMapper;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 问题服务接口
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
@Service
@Slf4j
public class QuestionService extends ServiceImpl<QuestionMapper, Question> {

    @Autowired
    private AnswerService answerService;
    @Autowired
    private DiagnoseDetailService diagnoseDetailService;

    public Response<Page<Question>> list(QuestionVO questionVO) {
        Response<Page<Question>> response = ResponseFactory.success();
        QueryWrapper<Question> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(questionVO.getTitle()), Question::getTitle, questionVO.getTitle())
                .eq(StringUtils.isNotBlank(questionVO.getType()), Question::getType, questionVO.getType())
                .like(StringUtils.isNotBlank(questionVO.getDescription()), Question::getDescription, questionVO.getDescription());
        queryWrapper.orderByDesc("create_time");
        Page<Question> page = new Page<>(questionVO.getPageIndex(), questionVO.getPageSize(), false);
        this.getBaseMapper().selectPage(page, queryWrapper);
        response.setData(page);
        return response;
    }

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    public Response<Question> get(String id) {
        Response<Question> response = ResponseFactory.success();
        try {
            Question question = this.getById(id);
            response.setData(question);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }

    /**
     * 获取
     *
     * @param questionId
     * @return
     */
    public QuestionInfoVO getQuestionInfoVO(String diagnoseId, String questionTemplateDetailId, String questionId, Boolean getDiagnose) {
        QuestionInfoVO questionInfoVO = new QuestionInfoVO();
        QuestionVO questionVO = new QuestionVO();
        questionInfoVO.setQuestion(questionVO);

        Question question = this.getById(questionId);
        BeanUtils.copyProperties(question, questionVO);
        if (getDiagnose) {
            Response<DiagnoseDetail> response = diagnoseDetailService.getByQuestionTemplateDetailId(diagnoseId, questionTemplateDetailId);
            if (response.isSuccess()) {
                questionInfoVO.setAnswerId(response.getData().getAnswerId());
                questionInfoVO.setAnswerDescription(response.getData().getAnswerDescription());
            }
        }

        questionInfoVO.setAnswers(answerService.getAnswersByQuestionId(questionId));

        return questionInfoVO;
    }

    /**
     * 保存问题信息
     *
     * @param questionVO
     * @return
     */
    @Transactional
    public Response<Question> saveInfo(QuestionVO questionVO) {
        Response<Question> response = ResponseFactory.success();
        try {
            // delete answers
            String questionId = questionVO.getId();
            if (StringUtils.isNotBlank(questionId)) {
                this.deleteEntity(List.of(questionId));
                answerService.deleteByQuestionId(questionId);
            }
            //
            
            Question question = new Question();
            BeanUtils.copyProperties(questionVO, question);
            boolean created = this.save(question);
            if (!created) {
                response = ResponseFactory.error(null);
            }
            response = ResponseFactory.success(question);
            Integer index = 0;
            for (AnswerVO answerVO : questionVO.getAnswers()) {
                Answer answer = new Answer();
                BeanUtils.copyProperties(answerVO, answer);
                answer.setQuestionId(question.getId());
                answer.setIndex(index);

                answerService.save(answer);
                index++;
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(null);
        }
        return response;
    }

    /**
     * 创建
     *
     * @param questionVO
     * @return
     */
    public Response<Question> saveEntity(QuestionVO questionVO) {
        Response<Question> response = ResponseFactory.success();
        try {
            Question question = new Question();
            BeanUtils.copyProperties(questionVO, question);
            boolean created = this.saveOrUpdate(question);
            if (!created) {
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
