package com.project.pet.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.Diagnose;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.domain.vo.DiagnoseVO;
import com.project.pet.mapper.DiagnoseMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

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
}
