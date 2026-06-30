package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.ElderPageQueryDto;
import com.zzyl.dto.NursingElderDto;
import com.zzyl.entity.Elder;
import com.zzyl.service.ElderService;
import com.zzyl.vo.ElderCheckInInfoVo;
import com.zzyl.vo.ElderPageQueryVo;
import com.zzyl.vo.ElderVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/elder")
@Api(tags = "客户老人管理")
public class ElderController {

    @Resource
    private ElderService elderService;

    @GetMapping("/selectList")
    @ApiOperation(value = "列表")
    public ResponseResult<List<ElderVo>> selectList() {
        return ResponseResult.success(elderService.selectList());
    }

    @GetMapping("/selectListByPage")
    @ApiOperation("分页查询老人列表")
    public ResponseResult<PageBean<ElderPageQueryVo>> selectListByPage(ElderPageQueryDto dto) {
        return ResponseResult.success(elderService.pageQuery(dto));
    }

    @GetMapping("/pageQuery")
    @ApiOperation(value = "老人分页查询")
    public ResponseResult<PageBean<ElderPageQueryVo>> pageQuery(ElderPageQueryDto dto) {
        return ResponseResult.success(elderService.pageQuery(dto));
    }

    @GetMapping("/selectByIdCard")
    @ApiOperation("根据身份证号查询老人")
    public ResponseResult<ElderVo> selectByIdCard(String idCardNo) {
        ElderVo elderVo = elderService.selectByIdCard(idCardNo);
        return ResponseResult.success(elderVo);
    }

    @GetMapping("/checkInInfo/{id}")
    @ApiOperation("获取老人入住信息")
    public ResponseResult<ElderCheckInInfoVo> checkInInfo(@PathVariable Long id) {
        return ResponseResult.success(elderService.getCheckInInfo(id));
    }

    @PutMapping("/setNursing")
    @ApiOperation(value = "设置护理员", notes = "设置护理员")
    public ResponseResult<Void> setNursing(@RequestBody List<NursingElderDto> nursingElders) {
        elderService.setNursing(nursingElders);
        return ResponseResult.success();
    }

    // === 协同管理-退住工作流 ===

    @PostMapping("/create")
    @ApiOperation("发起退住申请")
    public ResponseResult<Void> applyBack(@RequestBody Elder elder) {
        elderService.save(elder);
        return ResponseResult.success();
    }

    @PostMapping("/submit")
    @ApiOperation("提交退住申请")
    public ResponseResult<Void> examineSubmit(@RequestBody Elder elder) {
        elderService.updateById(elder);
        return ResponseResult.success();
    }

    @PutMapping("/reject")
    @ApiOperation("驳回退住")
    public ResponseResult<Void> rejectSubmit(String retreatCode, String reject, String taskId) {
        return ResponseResult.success();
    }

    @PutMapping
    @ApiOperation("转办退住")
    public ResponseResult<Void> turnSubmit(String retreatCode, String message, String taskId) {
        return ResponseResult.success();
    }

    @PutMapping("/revocation")
    @ApiOperation("撤销退住")
    public ResponseResult<Void> revocationSubmit(String retreatCode, Integer flowStatus, String taskId) {
        return ResponseResult.success();
    }

    @PutMapping("/cancel")
    @ApiOperation("取消退住")
    public ResponseResult<Void> cancelSubmit(String retreatCode, String taskId) {
        return ResponseResult.success();
    }
}
