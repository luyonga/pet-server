package com.project.pet.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.*;
import com.project.pet.domain.vo.AnswerVO;
import com.project.pet.domain.vo.QuestionInfoVO;
import com.project.pet.domain.vo.QuestionTemplateDetailGroupVO;
import com.project.pet.domain.vo.QuestionTemplateDetailVO;
import com.project.pet.domain.vo.QuestionTemplateVO;
import com.project.pet.domain.vo.QuestionVO;
import com.project.pet.mapper.QuestionTemplateDetailMapper;
import com.project.pet.mapper.TemplateQuestionRelationMapper;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/**
 * 问题模板明细服务接口
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
@Service
@Slf4j
public class QuestionTemplateDetailService extends ServiceImpl<QuestionTemplateDetailMapper, QuestionTemplateDetail>  {

    @Autowired
    private QuestionService questionService;
    @Autowired
    private DiagnoseService diagnoseService;
    @Autowired
    private AnswerService answerService;
    @Autowired
    private TemplateQuestionRelationMapper templateQuestionRelationMapper;

    /**
     * id查询
     *
     * @param id
     * @return
     */
    public Response<QuestionTemplateDetail> get(String id) {
        Response<QuestionTemplateDetail> response = ResponseFactory.success();
        try {
            QuestionTemplateDetail questionTemplateDetail = getById(id);
            response.setData(questionTemplateDetail);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }

    /**
     * 查询阶段所有问题
     *
     * @param questionTemplateDetailGroupVO
     * @return
     */
    public Response<QuestionTemplateDetailGroupVO> getGroupInfo(QuestionTemplateDetailGroupVO questionTemplateDetailGroupVO) {
        Response<QuestionTemplateDetailGroupVO> response = ResponseFactory.error();
        try {
            QuestionTemplateDetailGroupVO result = new QuestionTemplateDetailGroupVO();
            QueryWrapper<QuestionTemplateDetail> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(QuestionTemplateDetail::getQuestionTemplateId, questionTemplateDetailGroupVO.getQuestionTemplateId())
                    .orderByAsc(QuestionTemplateDetail::getGroupIndex)
                    .orderByAsc(QuestionTemplateDetail::getIndex);
            List<QuestionTemplateDetail> questionTemplateDetails = this.list(queryWrapper);
            if (CollectionUtils.isEmpty(questionTemplateDetails)) {
                response = ResponseFactory.error();
                return response;
            }
            // 获取诊断
            Diagnose diagnose = new Diagnose();
            if (questionTemplateDetailGroupVO.getGetDiagnose()) {
                Response<Diagnose> res = diagnoseService.getByQuestionTemplateId(questionTemplateDetailGroupVO.getQuestionTemplateId());
                if (res.isSuccess()) {
                    diagnose = res.getData();
                }
            }
            // 复制问题模板明细数据
            List<QuestionTemplateDetailVO> questionTemplateDetailVOList = new ArrayList<>();
            for (QuestionTemplateDetail questionTemplateDetail : questionTemplateDetails) {
                QuestionTemplateDetailVO questionTemplateDetailVO = new QuestionTemplateDetailVO();
                BeanUtils.copyProperties(questionTemplateDetail, questionTemplateDetailVO);
                QuestionInfoVO questionInfoVO = questionService.getQuestionInfoVO(diagnose.getId(), questionTemplateDetail.getId(), questionTemplateDetail.getQuestionId(), questionTemplateDetailGroupVO.getGetDiagnose());
                questionTemplateDetailVO.setQuestionInfo(questionInfoVO);
                questionTemplateDetailVOList.add(questionTemplateDetailVO);
            }

            //包装返回结果
            result.setQuestionTemplateId(questionTemplateDetailGroupVO.getQuestionTemplateId());
            result.setGroupIndex(questionTemplateDetailGroupVO.getGroupIndex());
            result.setGroup(questionTemplateDetails.get(0).getGroup());
            result.setQuestionTemplateDetailList(questionTemplateDetailVOList);
            result.setHasNextGroup(this.hasNextGroup(questionTemplateDetailGroupVO.getQuestionTemplateId(), questionTemplateDetailGroupVO.getGroupIndex()));

            response.setData(result);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }

    public Response<List<QuestionTemplateDetailVO>> getTemplateInfo(String questionTemplateId) {
        Response<List<QuestionTemplateDetailVO>> response = ResponseFactory.error();

        List<QuestionTemplateDetailVO> result = new ArrayList<>();
        QueryWrapper<QuestionTemplateDetail> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(QuestionTemplateDetail::getQuestionTemplateId, questionTemplateId)
                    .orderByAsc(QuestionTemplateDetail::getGroupIndex)
                    .orderByAsc(QuestionTemplateDetail::getIndex);
        List<QuestionTemplateDetail> questionTemplateDetails = this.list(queryWrapper);

        if (CollectionUtils.isEmpty(questionTemplateDetails)) {
            response.setData(result);
            return response;
        }

        List<TemplateQuestionRelation> relations = templateQuestionRelationMapper.queryTemplateQuestionRelation(questionTemplateId);

        Map<String, List<TemplateQuestionRelation>> templateDetailQuestionMap
                = relations.stream().collect(Collectors.groupingBy(TemplateQuestionRelation::getTemplateDetailId));

        List<String> questionIds = relations.stream().map(TemplateQuestionRelation::getQuestionId).collect(Collectors.toList());

        List<Question> questions = questionService.listByIds(questionIds);
        Map<String, Question> questionMap = questions.stream().collect(Collectors.toMap(Question::getId, Function.identity()));

        QueryWrapper<Answer> queryAnswerWrapper = new QueryWrapper<>();
        queryAnswerWrapper.in("questionId", questionIds);
        List<Answer> answers = answerService.list(queryAnswerWrapper);
        Map<String, List<Answer>> questionAnswerMap = answers.stream().collect(Collectors.groupingBy(Answer::getQuestionId));

        if (CollectionUtils.isEmpty(questionTemplateDetails)) {
            return response;
        }

        for (QuestionTemplateDetail questionTemplateDetail : questionTemplateDetails) {
            QuestionTemplateDetailVO questionTemplateDetailVO = new QuestionTemplateDetailVO();
            BeanUtils.copyProperties(questionTemplateDetail, questionTemplateDetailVO);
            List<TemplateQuestionRelation> templateQuestionRelations = templateDetailQuestionMap.get(questionTemplateDetail.getId());
            if (CollectionUtils.isEmpty(templateQuestionRelations)) continue;
            List<QuestionVO> questionVos = new ArrayList<>();
            templateQuestionRelations.forEach(relation -> {
                QuestionVO questionVO = new QuestionVO();
                Question question = questionMap.get(relation.getQuestionId());
                BeanUtils.copyProperties(question, questionVO);
                List<Answer> questionAnswers = questionAnswerMap.get(question.getId());
                List<AnswerVO> answerVOs = new ArrayList<>();
                questionAnswers.forEach(ans -> {
                    AnswerVO answerVO = new AnswerVO();
                    BeanUtils.copyProperties(ans, answerVO);
                    answerVOs.add(answerVO);
                });
                questionVO.setAnswers(answerVOs);
                questionVos.add(questionVO);
            });
            questionTemplateDetailVO.setQuestions(questionVos);
            
            result.add(questionTemplateDetailVO);
        }
        response.setData(result);
        return response;
    }

    /**
     * 创建
     *
     * @param questionTemplateDetailVO
     * @return response
     */
    public Response<QuestionTemplateDetail> saveEntity(QuestionTemplateDetailVO questionTemplateDetailVO) {
        Response<QuestionTemplateDetail> response = ResponseFactory.success();
        try {

            QuestionTemplateDetail questionTemplateDetail = new QuestionTemplateDetail();
            BeanUtils.copyProperties(questionTemplateDetailVO, questionTemplateDetail);
            questionTemplateDetail.setGroupIndex(this.getNextGroupIndex(questionTemplateDetail.getQuestionTemplateId()));
            boolean created = this.save(questionTemplateDetail);
            if (!created) {
                response = ResponseFactory.error(null);
            }

            List<QuestionVO> questions = questionTemplateDetailVO.getQuestions();
            for (QuestionVO question : questions) {
                // 如果不是已选问题，额外保存此问题
                Response<Question> questionResponse = questionService.saveInfo(question);
                if (questionResponse.isError()) {
                    return ResponseFactory.error(null, "问题保存失败");
                }
                //
                String questionId = questionResponse.getData().getId();
                //
                TemplateQuestionRelation relation = new TemplateQuestionRelation();
                relation.setTemplateId(questionTemplateDetailVO.getQuestionTemplateId());
                relation.setTemplateDetailId(questionTemplateDetail.getId());
                relation.setQuestionId(questionId);
                templateQuestionRelationMapper.insert(relation);
                response = ResponseFactory.success(questionTemplateDetail);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(null);
        }
        return response;
    }

    /**
     * 创建问题模板明细
     *
     * @param questionTemplateDetailVOList
     * @return response
     */
    public Response<Boolean> batchSave(String templateId, List<QuestionTemplateDetailVO> questionTemplateDetailVOList) {
        Response<Boolean> response = ResponseFactory.success();
        List<String> savedIds = new ArrayList<>();
        try {
            //
            QueryWrapper<QuestionTemplateDetail> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(QuestionTemplateDetail::getQuestionTemplateId, templateId);
            baseMapper.delete(queryWrapper);
            QueryWrapper<TemplateQuestionRelation> deleteRelationWrapper = new QueryWrapper<>();
            deleteRelationWrapper.lambda().eq(TemplateQuestionRelation::getTemplateId, templateId);
            templateQuestionRelationMapper.delete(deleteRelationWrapper);
            //
            for (QuestionTemplateDetailVO questionTemplateDetailVO : questionTemplateDetailVOList) {
                Response<QuestionTemplateDetail> singleResponse = this.saveEntity(questionTemplateDetailVO);
                QuestionTemplateDetail questionTemplateDetail = singleResponse.getData();
                if (response.isError()) {
                    response = ResponseFactory.error();
                    break;
                }
                savedIds.add(questionTemplateDetail.getId());
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(null);
        } finally {
            if (response.isError() && !CollectionUtils.isEmpty(savedIds)) {
                this.removeBatchByIds(savedIds);
            }
        }
        return response;
    }

    /**
     * 删除
     *
     * @param id
     * @return response
     */
    public Response<Boolean> deleteEntity(String id) {
        Response<Boolean> response = ResponseFactory.success(Boolean.TRUE);
        try {
            this.getBaseMapper().deleteById(id);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(Boolean.FALSE);
        }

        return response;
    }

    /**
     * 查询列表
     *
     * @return response
     */
    public Response<List<QuestionTemplateDetail>> findEntities() {
        List<QuestionTemplateDetail> list = new ArrayList<>();
        Response<List<QuestionTemplateDetail>> response = new Response<>(list);
        QueryWrapper<QuestionTemplateDetail> queryWrapper = new QueryWrapper<>();
        try {
            list = this.getBaseMapper().selectList(queryWrapper);
            response.setData(list);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(new ArrayList<>());
        }

        return response;
    }

    /**
     * 获取下一个分组顺序
     *
     * @param questionTemplateId
     * @return
     */
    public Integer getNextGroupIndex(String questionTemplateId) {
        Integer groupIndex = 0;
        try {
            QueryWrapper<QuestionTemplateDetail> queryWrapper = new QueryWrapper<>();
            queryWrapper
                    .select("MAX(groupIndex) as groupIndex")
                    .eq("questionTemplateId", questionTemplateId);
            QuestionTemplateDetail questionTemplateDetail = this.getBaseMapper().selectOne(queryWrapper);
            if (questionTemplateDetail != null) {
                groupIndex = questionTemplateDetail.getGroupIndex() + 1;
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }

        return groupIndex;
    }

    /**
     * 检查是否有下一个阶段
     *
     * @param questionTemplateId
     * @param groupIndex
     * @return
     */
    public Boolean hasNextGroup(String questionTemplateId, Integer groupIndex) {
        Boolean hasNext = Boolean.FALSE;
        try {
            QueryWrapper<QuestionTemplateDetail> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(QuestionTemplateDetail::getQuestionTemplateId, questionTemplateId)
                    .eq(QuestionTemplateDetail::getGroupIndex, groupIndex + 1);
            hasNext = this.exists(queryWrapper);
        } catch (Exception e) {
            log.error(e.getMessage());
        }

        return hasNext;
    }
}
