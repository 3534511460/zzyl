package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.CheckInPageQueryDto;
import com.zzyl.entity.CheckIn;
import com.zzyl.service.CheckInService;
import com.zzyl.vo.CheckInPageQueryVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/checkIn")
@Api(tags = "入住办理流程")
public class CheckInFlowController {

    @Autowired
    private CheckInService checkInService;

    @GetMapping("/selectByPage")
    @ApiOperation("分页查询入住申请")
    public ResponseResult<PageBean<CheckInPageQueryVo>> selectByPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        CheckInPageQueryDto dto = new CheckInPageQueryDto();
        dto.setPageNum(pageNum);
        dto.setPageSize(pageSize);
        return ResponseResult.success(checkInService.pageQuery(dto));
    }

    @GetMapping
    @ApiOperation("获取入住信息")
    public ResponseResult<CheckIn> getCheckInfo(Long id) {
        return ResponseResult.success(checkInService.getById(id));
    }

    @PostMapping("/create")
    @ApiOperation("创建入住申请")
    public ResponseResult<Void> create(@RequestBody CheckIn checkIn) {
        checkInService.save(checkIn);
        return ResponseResult.success();
    }

    @PostMapping("/review")
    @ApiOperation("评估入住")
    public ResponseResult<Void> review(@RequestBody CheckIn checkIn) {
        checkInService.updateById(checkIn);
        return ResponseResult.success();
    }

    @PostMapping
    @ApiOperation("配置入住")
    public ResponseResult<Void> config(@RequestBody CheckIn checkIn) {
        checkInService.updateById(checkIn);
        return ResponseResult.success();
    }

    @PostMapping("/sign")
    @ApiOperation("签约")
    public ResponseResult<Void> sign(@RequestBody CheckIn checkIn) {
        checkInService.updateById(checkIn);
        return ResponseResult.success();
    }

    @PutMapping("/submit")
    @ApiOperation("提交入住")
    public ResponseResult<Void> submit(Long id, String message, String taskId) {
        CheckIn checkIn = new CheckIn();
        checkIn.setId(id);
        checkIn.setStatus(1);
        checkInService.updateById(checkIn);
        return ResponseResult.success();
    }

    @PutMapping("/reject")
    @ApiOperation("驳回入住")
    public ResponseResult<Void> reject(Long id, String message, String taskId) {
        CheckIn checkIn = new CheckIn();
        checkIn.setId(id);
        checkIn.setStatus(2);
        checkIn.setRemark(message);
        checkInService.updateById(checkIn);
        return ResponseResult.success();
    }

    @PutMapping
    @ApiOperation("转办")
    public ResponseResult<Void> turn(Long id, String message, String taskId) {
        return ResponseResult.success();
    }

    @PutMapping("/revocation")
    @ApiOperation("撤销")
    public ResponseResult<Void> revocation(Long id, Integer flowStatus, String taskId) {
        CheckIn checkIn = new CheckIn();
        checkIn.setId(id);
        checkIn.setStatus(3);
        checkInService.updateById(checkIn);
        return ResponseResult.success();
    }

    @PutMapping("/cancel")
    @ApiOperation("取消入住")
    public ResponseResult<Void> cancel(Long id, String taskId) {
        CheckIn checkIn = new CheckIn();
        checkIn.setId(id);
        checkIn.setStatus(4);
        checkInService.updateById(checkIn);
        return ResponseResult.success();
    }
}
