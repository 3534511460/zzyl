package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.CheckInApplyDto;
import com.zzyl.dto.CheckInPageQueryDto;
import com.zzyl.dto.HealthAssessmentDto;
import com.zzyl.entity.HealthAssessment;
import com.zzyl.service.CheckInService;
import com.zzyl.service.HealthAssessmentService;
import com.zzyl.vo.CheckInDetailVo;
import com.zzyl.vo.CheckInPageQueryVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/check-in")
@Api(tags = "入住管理相关接口")
@Slf4j
public class CheckInController {

    @Autowired
    private CheckInService checkInService;

    @Autowired
    private HealthAssessmentService healthAssessmentService;

    @GetMapping("/pageQuery")
    @ApiOperation(value = "分页查询入住列表")
    public ResponseResult<PageBean<CheckInPageQueryVo>> pageQuery(CheckInPageQueryDto dto) {
        return ResponseResult.success(checkInService.pageQuery(dto));
    }

    @PostMapping("/apply")
    @ApiOperation("申请入住")
    public ResponseResult<Void> apply(@RequestBody CheckInApplyDto dto) {
        checkInService.apply(dto);
        return ResponseResult.success();
    }

    @GetMapping("/detail/{id}")
    @ApiOperation("入住详情")
    public ResponseResult<CheckInDetailVo> detail(@PathVariable Long id) {
        return ResponseResult.success(checkInService.getDetail(id));
    }

    @GetMapping("/health/pageQuery")
    @ApiOperation("分页查询健康评估")
    public ResponseResult<PageBean<HealthAssessment>> healthPageQuery(HealthAssessmentDto dto) {
        return ResponseResult.success(healthAssessmentService.pageQuery(dto));
    }

    @PostMapping("/health/save")
    @ApiOperation("保存健康评估")
    public ResponseResult<Void> saveHealthAssessment(HealthAssessmentDto dto, @RequestParam(value = "file", required = false) MultipartFile file) {
        healthAssessmentService.saveAssessment(dto, file);
        return ResponseResult.success();
    }

    @GetMapping("/health/{id}")
    @ApiOperation("健康评估详情")
    public ResponseResult<HealthAssessment> healthDetail(@PathVariable Long id) {
        return ResponseResult.success(healthAssessmentService.getDetail(id));
    }
}
