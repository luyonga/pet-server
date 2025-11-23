package com.project.pet.service;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.auth.domain.PetUserDetail;
import com.project.pet.domain.*;
import com.project.pet.domain.vo.DiagnoseVO;
import com.project.pet.domain.vo.QuestionTemplateDetailVO;
import com.project.pet.domain.vo.QuestionVO;
import com.project.pet.mapper.DiagnoseMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 诊断服务
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Service
@Slf4j
public class DiagnoseService extends ServiceImpl<DiagnoseMapper, Diagnose> {

    @Autowired
    private DiagnoseDetailService diagnoseDetailService;

    /**
     * 查询诊断列表
     *
     * @param diagnoseVO
     * @return
     */
    public Response<List<Diagnose>> find(DiagnoseVO diagnoseVO) {
        Response<List<Diagnose>> response = ResponseFactory.success(null);

        try {
            User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            QueryWrapper<Diagnose> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(StringUtils.isNotBlank(diagnoseVO.getName()), Diagnose::getName, diagnoseVO.getName())
                    .eq(Diagnose::getUserId, user.getId());
            List<Diagnose> diagnoses = baseMapper.selectList(queryWrapper);
            response.setData(diagnoses);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(null);
        }

        return response;
    }

    /**
     * 保存诊断
     *
     * @param diagnoseVO
     * @return
     */
    public Response<Diagnose> saveEntity(DiagnoseVO diagnoseVO) {
        Response<Diagnose> response = new Response<>();
        try {
            Diagnose diagnose = new Diagnose();
            BeanUtils.copyProperties(diagnoseVO, diagnose);
            boolean created = this.save(diagnose);
            if (!created) {
                response = ResponseFactory.error();
            }
            response.setData(diagnose);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }

    /**
     * 用问题模板获取诊断
     *
     * @param questionTemplateId
     * @return
     */
    public Response<Diagnose> getByQuestionTemplateId(String questionTemplateId) {
        Response<Diagnose> response = new Response<>();
        try {
            QueryWrapper<Diagnose> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(Diagnose::getQuestionTemplateId, questionTemplateId);
            Diagnose diagnose = this.getOne(queryWrapper);
            response.setData(diagnose);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }

    /**
     * 保存诊断
     *
     * @param diagnoseVO
     * @return
     */
    public Response<Diagnose> doDiagnose(DiagnoseVO diagnoseVO) {
        Response<Diagnose> response = ResponseFactory.error();
        try {
            if (CollUtil.isEmpty(diagnoseVO.getQuestionTemplateDetails())) {
                return  response;
            }
            if (StringUtils.isBlank(diagnoseVO.getQuestionTemplateId())) {
                return  response;
            }
            User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            Diagnose diagnose = new Diagnose();
            diagnose.setQuestionTemplateId(diagnoseVO.getQuestionTemplateId());
            diagnose.setUserId(user.getId());
            boolean created = this.save(diagnose);
            if (created) {
                for (QuestionTemplateDetailVO questionTemplateDetailVO : diagnoseVO.getQuestionTemplateDetails()) {
                    for (QuestionVO questionVO : questionTemplateDetailVO.getQuestions()) {
                        DiagnoseDetail diagnoseDetail = new DiagnoseDetail();
                        diagnoseDetail.setDiagnoseId(diagnose.getId());
                        diagnoseDetail.setQuestionTemplateDetailId(questionTemplateDetailVO.getQuestionTemplateId());
                        diagnoseDetail.setQuestionId(questionVO.getId().toString());
                        diagnoseDetail.setAnswerId(questionVO.getCheckedAnswer());
                        diagnoseDetailService.save(diagnoseDetail);
                    }
                }
            }
            response = ResponseFactory.success(diagnose);
        } catch (Exception e) {
            log.error(e.getMessage(),e);
            response = ResponseFactory.error(null);
        }

        return response;
    }
}
