package com.project.pet.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.auth.domain.PetUserDetail;
import com.project.pet.domain.*;
import com.project.pet.domain.vo.BatchDiagnoseVO;
import com.project.pet.domain.vo.DiagnoseDetailVO;
import com.project.pet.mapper.DiagnoseDetailMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 诊断明细服务
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@Service
@Slf4j
public class DiagnoseDetailService extends ServiceImpl<DiagnoseDetailMapper, DiagnoseDetail> {

    @Autowired
    private DiagnoseService diagnoseService;
    @Autowired
    private QuestionTemplateService questionTemplateService;

    /**
     * 创建
     *
     * @param diagnoseDetailVO
     * @return
     */
    public Response<DiagnoseDetail> saveEntity(DiagnoseDetailVO diagnoseDetailVO) {
        Response<DiagnoseDetail> response = ResponseFactory.success();
        try {
            DiagnoseDetail diagnoseDetail = new DiagnoseDetail();
            BeanUtils.copyProperties(diagnoseDetailVO, diagnoseDetail);
            boolean created = this.save(diagnoseDetail);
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
     * 批量创建
     *
     * @param batchDiagnoseVO
     * @return
     */
    public Response<Boolean> batchSaveEntity(BatchDiagnoseVO batchDiagnoseVO) {
        Response<Boolean> response = ResponseFactory.success();
        List<DiagnoseDetail> diagnoseDetailList = new ArrayList<>();
        try {
            User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            QuestionTemplate questionTemplate = questionTemplateService.getById(batchDiagnoseVO.getQuestionTemplateId());
            if (questionTemplate == null) {
                response = ResponseFactory.error();
                return response;
            }
            Diagnose diagnose;
            if (StringUtils.isNotBlank(batchDiagnoseVO.getDiagnoseId())) {
                diagnose = diagnoseService.getById(batchDiagnoseVO.getDiagnoseId());
            } else {
                diagnose = new Diagnose();
                diagnose.setName(questionTemplate.getOutline());
                diagnose.setUserId(user.getId());
                boolean saved = diagnoseService.save(diagnose);
                if (!saved) {
                    response = ResponseFactory.error();
                    return response;
                }
            }
            for (DiagnoseDetailVO diagnoseDetailVO : batchDiagnoseVO.getDiagnoseDetails()) {
                if (StringUtils.isBlank(diagnoseDetailVO.getDiagnoseId())) {
                    diagnoseDetailVO.setDiagnoseId(diagnose.getId());
                }
                DiagnoseDetail diagnoseDetail = new DiagnoseDetail();
                BeanUtils.copyProperties(diagnoseDetailVO, diagnoseDetail);

                diagnoseDetailList.add(diagnoseDetail);
            }
            boolean saved = this.saveBatch(diagnoseDetailList);
            if (!saved) {
                response = ResponseFactory.error(null);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(null);
        }
        return response;
    }

    /**
     * 获取诊断结果
     *
     * @param diagnoseId
     * @param questionTemplateDetailId
     * @return
     */
    Response<DiagnoseDetail> getByQuestionTemplateDetailId(String diagnoseId, String questionTemplateDetailId) {
        Response<DiagnoseDetail> response = ResponseFactory.success();
        try {
            QueryWrapper<DiagnoseDetail> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(DiagnoseDetail::getDiagnoseId, diagnoseId)
                    .eq(DiagnoseDetail::getQuestionTemplateDetailId, questionTemplateDetailId);
            DiagnoseDetail diagnoseDetail = this.getBaseMapper().selectOne(queryWrapper);
            response.setData(diagnoseDetail);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }
}
