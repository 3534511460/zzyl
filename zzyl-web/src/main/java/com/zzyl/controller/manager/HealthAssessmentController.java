package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.HealthAssessmentDto;
import com.zzyl.entity.HealthAssessment;
import com.zzyl.service.HealthAssessmentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/health")
@Api(tags = "健康评估相关接口")
public class HealthAssessmentController {

    @Autowired
    HealthAssessmentService healthAssessmentService;

    @GetMapping("/pageQuery")
    @ApiOperation(value = "分页查询健康评估列表")
    public ResponseResult<PageBean<HealthAssessment>> pageQuery(HealthAssessmentDto dto) {
        return ResponseResult.success(healthAssessmentService.pageQuery(dto));
    }

    @GetMapping("/{id}")
    @ApiOperation("健康评估详情")
    public ResponseResult<HealthAssessment> getDetail(@PathVariable Long id) {
        return ResponseResult.success(healthAssessmentService.getDetail(id));
    }
}
