package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.NursingTaskPageQueryDto;
import com.zzyl.service.NursingTaskService;
import com.zzyl.vo.NursingTaskVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/nursingTask")
@Api(tags = "护理任务管理")
public class NursingTaskController {

    @Resource
    private NursingTaskService nursingTaskService;

    @GetMapping("/page")
    @ApiOperation("分页查询任务")
    public ResponseResult<PageBean<NursingTaskVo>> pageQuery(NursingTaskPageQueryDto dto) {
        PageBean<NursingTaskVo> pageBean = nursingTaskService.pageQuery(dto);
        return ResponseResult.success(pageBean);
    }

    @PutMapping("/do")
    @ApiOperation("执行护理任务")
    public ResponseResult<Void> executePlan(Long taskId, String estimatedServerTime, String mark, String taskImage) {
        nursingTaskService.executeTask(taskId, estimatedServerTime, mark, taskImage);
        return ResponseResult.success();
    }

    @PutMapping("/cancel")
    @ApiOperation("取消护理任务")
    public ResponseResult<Void> cancelPlan(Long taskId, String reason) {
        nursingTaskService.cancelTask(taskId, reason);
        return ResponseResult.success();
    }

    @PutMapping("/updateTime")
    @ApiOperation("修改任务时间")
    public ResponseResult<Void> changePlanTime(Long taskId, String estimatedServerTime) {
        nursingTaskService.updateTime(taskId, estimatedServerTime);
        return ResponseResult.success();
    }

    @GetMapping
    @ApiOperation("获取任务详情")
    public ResponseResult<NursingTaskVo> getTaskDetail(Long taskId) {
        return ResponseResult.success(nursingTaskService.getTaskDetail(taskId));
    }
}
