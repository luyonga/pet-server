package com.project.pet.controller;

import com.project.pet.base.domain.RecordCmd;
import com.project.pet.domain.Diagnose;
import com.project.pet.domain.Response;
import com.project.pet.domain.vo.PageData;
import com.project.pet.domain.vo.PageQry;
import com.project.pet.service.DiagnoseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 诊断
 *
 */
@RestController
@RequestMapping("/pet/diagnose")
public class DiagnoseController {

    @Autowired
    private DiagnoseService diagnoseService;

    @PostMapping("find")
    public Response<PageData<Diagnose>> find(@RequestBody PageQry req) {
        PageData<Diagnose> diagnosePageData = diagnoseService.find(req);
        return Response.success(diagnosePageData);
    }

    @PostMapping("get")
    public Response<Diagnose> get(@RequestBody RecordCmd req) {
        Diagnose byId = diagnoseService.getById(req.getId());
        return Response.success(byId);
    }

    @PostMapping("doDiagnose")
    public Response<Diagnose> doDiagnose(@RequestBody Diagnose req) {
        Diagnose diagnose = diagnoseService.doDiagnose(req);
        return Response.success(diagnose);
    }
}
