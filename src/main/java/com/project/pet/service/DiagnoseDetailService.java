package com.project.pet.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.Article;
import com.project.pet.domain.DiagnoseDetail;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.domain.vo.DiagnoseDetailVO;
import com.project.pet.mapper.DiagnoseDetailMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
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
     * @param diagnoseDetailVOList
     * @return
     */
    public Response<Boolean> batchSaveEntity(List<DiagnoseDetailVO> diagnoseDetailVOList) {
        Response<Boolean> response = ResponseFactory.success();
        List<DiagnoseDetail> diagnoseDetailList = new ArrayList<>();
        try {
            for (DiagnoseDetailVO diagnoseDetailVO : diagnoseDetailVOList) {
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
