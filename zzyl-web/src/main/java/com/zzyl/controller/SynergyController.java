package com.zzyl.controller;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.CheckInPageQueryDto;
import com.zzyl.dto.ElderPageQueryDto;
import com.zzyl.entity.Elder;
import com.zzyl.service.CheckInService;
import com.zzyl.service.ElderService;
import com.zzyl.vo.CheckInPageQueryVo;
import com.zzyl.vo.ElderPageQueryVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Api(tags = "协同管理")
public class SynergyController {

    @Autowired
    private CheckInService checkInService;
    @Autowired
    private ElderService elderService;

    @PostMapping("/pending_tasks/selectByPage")
    @ApiOperation("分页查询待办任务")
    public ResponseResult<PageBean<CheckInPageQueryVo>> pendingTasks(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        CheckInPageQueryDto dto = new CheckInPageQueryDto();
        dto.setPageNum(pageNum);
        dto.setPageSize(pageSize);
        return ResponseResult.success(checkInService.pageQuery(dto));
    }

    @PostMapping("/applications/selectByPage")
    @ApiOperation("分页查询申请列表")
    public ResponseResult<PageBean<CheckInPageQueryVo>> applications(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        CheckInPageQueryDto dto = new CheckInPageQueryDto();
        dto.setPageNum(pageNum);
        dto.setPageSize(pageSize);
        return ResponseResult.success(checkInService.pageQuery(dto));
    }

    @GetMapping("/elder")
    @ApiOperation("获取退住编码/老人信息")
    public ResponseResult<Elder> getElder(Long id) {
        return ResponseResult.success(elderService.getById(id));
    }

    @PostMapping("/elder/selectByPage")
    @ApiOperation("分页查询老人")
    public ResponseResult<PageBean<ElderPageQueryVo>> selectElderByPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        ElderPageQueryDto dto = new ElderPageQueryDto();
        dto.setPageNum(pageNum);
        dto.setPageSize(pageSize);
        return ResponseResult.success(elderService.pageQuery(dto));
    }
}
