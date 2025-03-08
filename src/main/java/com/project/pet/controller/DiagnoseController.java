package com.project.pet.controller;

import com.project.pet.domain.Diagnose;
import com.project.pet.domain.DiagnoseDetail;
import com.project.pet.domain.Response;
import com.project.pet.domain.vo.BatchDiagnoseVO;
import com.project.pet.domain.vo.DiagnoseDetailVO;
import com.project.pet.domain.vo.DiagnoseVO;
import com.project.pet.domain.vo.QuestionTemplateDetailVO;
import com.project.pet.service.DiagnoseDetailService;
import com.project.pet.service.DiagnoseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 诊断
 *
 * @Author 邹强
 * @Date 2024/7/14
 * @Version 1.0.0
 */
@RestController
@RequestMapping("/pet/diagnose")
public class DiagnoseController {

    @Autowired
    private DiagnoseService diagnoseService;
    @Autowired
    private DiagnoseDetailService diagnoseDetailService;

    @PostMapping("saveDiagnose")
    public Response<Diagnose> saveDiagnose(@RequestBody @Validated DiagnoseVO diagnoseVO) {
        return diagnoseService.saveEntity(diagnoseVO);
    }

    @PostMapping("saveDiagnoseDetail")
    public Response<DiagnoseDetail> saveDiagnoseDetail(@RequestBody @Validated DiagnoseDetailVO diagnoseDetailVO) {
        return diagnoseDetailService.saveEntity(diagnoseDetailVO);
    }

    @PostMapping("batchSaveDiagnoseDetail")
    public Response<Boolean> batchSaveDiagnoseDetail(@RequestBody BatchDiagnoseVO batchDiagnoseVO) {
        return diagnoseDetailService.batchSaveEntity(batchDiagnoseVO);
    }

    @PostMapping("find")
    public Response<List<Diagnose>> find(@RequestBody DiagnoseVO diagnoseVO) {
        return diagnoseService.find(diagnoseVO);
    }

    @PostMapping("doDiagnose")
    public Response<Diagnose> doDiagnose(@RequestBody DiagnoseVO diagnoseVO) {
        return diagnoseService.doDiagnose(diagnoseVO);
    }
}
