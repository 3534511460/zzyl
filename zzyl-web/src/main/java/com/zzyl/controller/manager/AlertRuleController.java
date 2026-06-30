package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.AlertRuleDto;
import com.zzyl.dto.AlertRuleQueryDto;
import com.zzyl.service.AlertRuleService;
import com.zzyl.vo.AlertRuleVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/alert-rule")
@Api(tags = "报警规则相关接口")
@RequiredArgsConstructor
public class AlertRuleController {

    private final AlertRuleService alertRuleService;

    @GetMapping("/get-page")
    @ApiOperation("分页查询报警规则")
    public ResponseResult<PageBean<AlertRuleVo>> pageQuery(AlertRuleQueryDto dto) {
        return ResponseResult.success(alertRuleService.pageQuery(dto));
    }

    @PostMapping("/create")
    @ApiOperation("创建报警规则")
    public ResponseResult<Void> create(@RequestBody AlertRuleDto dto) {
        alertRuleService.createRule(dto);
        return ResponseResult.success();
    }

    @PutMapping("/update/{id}")
    @ApiOperation("修改报警规则")
    public ResponseResult<Void> update(@PathVariable Long id, @RequestBody AlertRuleDto dto) {
        alertRuleService.updateRule(id, dto);
        return ResponseResult.success();
    }

    @DeleteMapping("/delete/{id}")
    @ApiOperation("删除报警规则")
    public ResponseResult<Void> delete(@PathVariable Long id) {
        alertRuleService.deleteRule(id);
        return ResponseResult.success();
    }

    @PutMapping("/{id}/status/{status}")
    @ApiOperation("修改报警规则状态")
    public ResponseResult<Void> updateStatus(@PathVariable Long id, @PathVariable Integer status) {
        alertRuleService.updateStatus(id, status);
        return ResponseResult.success();
    }

    @GetMapping("/read/{id}")
    @ApiOperation("获取报警规则详情")
    public ResponseResult<AlertRuleVo> read(@PathVariable Long id) {
        return ResponseResult.success(alertRuleService.findById(id));
    }
}
