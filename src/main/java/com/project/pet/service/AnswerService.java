package com.project.pet.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.Answer;
import com.project.pet.domain.vo.AnswerVO;
import com.project.pet.mapper.AnswerMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Service
public class AnswerService extends ServiceImpl<AnswerMapper, Answer> {

    /**
     * 获取所有答案
     *
     * @param questionId
     * @return
     */
    public List<AnswerVO> getAnswersByQuestionId(String questionId) {
        List<AnswerVO> answerVOS = new ArrayList<>();
        QueryWrapper<Answer> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Answer::getQuestionId, questionId)
                .orderByAsc(Answer::getIndex);
        List<Answer> answers = this.getBaseMapper().selectList(queryWrapper);
        for (Answer answer : answers) {
            AnswerVO answerVO = new AnswerVO();
            BeanUtils.copyProperties(answer, answerVO);

            answerVOS.add(answerVO);
        }
        return answerVOS;
    }

    public int deleteByQuestionId(String questionId) {
        QueryWrapper<Answer> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Answer::getQuestionId, questionId);
        return this.getBaseMapper().delete(queryWrapper);
    }

    public void batchUpdate(String questionId,List<AnswerVO> answers){
        Map<String, Answer> answerMap = new LambdaQueryChainWrapper<>(this.getBaseMapper())
                .eq(Answer::getQuestionId, questionId)
                .list()
                .stream()
                .collect(Collectors.toMap(Answer::getId, Function.identity()));

        for (int i = 0; i < answers.size(); i++) {
            AnswerVO answerVO = answers
                    .get(i);
            if(answerVO.getId()!=null){
                answerMap.remove(answerVO.getId());
                Answer answer = new Answer();
                BeanUtils.copyProperties(answerVO, answer);
                answer.setQuestionId(questionId);
                answer.setIndex(answerVO.getIndex());
                updateById(answer);
            }else{
                Answer answer = new Answer();
                BeanUtils.copyProperties(answerVO, answer);
                answer.setQuestionId(questionId);
                answer.setIndex(answerVO.getIndex());
                save(answer);
            }

        }
        if (!answerMap.isEmpty()) {
            removeBatchByIds(answerMap.keySet());
        }
    }

}
