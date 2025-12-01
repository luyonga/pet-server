package com.project.pet.service;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.auth.domain.PetUserDetail;
import com.project.pet.domain.*;
import com.project.pet.domain.vo.DiagnoseVO;
import com.project.pet.domain.vo.QuestionVO;
import com.project.pet.mapper.DiagnoseMapper;
import com.project.pet.util.UserContext;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
     *
     */
    public Diagnose doDiagnose(Diagnose req) {
        User user = UserContext.get();
        req.setUserId(user.getId());
        req.setName(StrUtil.format("诊断结果-{}-{}", user.getName(), LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))));
        this.getBaseMapper().insert( req);
        return this.getBaseMapper().selectById(req.getId());
    }
}
