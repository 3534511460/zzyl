package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.NursingPlanDto;
import com.zzyl.dto.NursingPlanPageQueryDto;
import com.zzyl.service.NursingPlanService;
import com.zzyl.vo.NursingPlanVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nursing/plan")
@Api(tags = "护理计划管理")
@Slf4j
public class NursingPlanController {

    @Autowired
    private NursingPlanService nursingPlanService;

    @GetMapping
    @ApiOperation("查询所有护理计划")
    public ResponseResult<List<NursingPlanVo>> getAll() {
        return ResponseResult.success(nursingPlanService.getAll());
    }

    @GetMapping("/search")
    @ApiOperation("分页搜索护理计划")
    public ResponseResult<PageBean<NursingPlanVo>> search(NursingPlanPageQueryDto dto) {
        return ResponseResult.success(nursingPlanService.search(dto));
    }

    @GetMapping("/{id}")
    @ApiOperation("获取护理计划详情")
    public ResponseResult<NursingPlanVo> getById(@PathVariable Long id) {
        return ResponseResult.success(nursingPlanService.findById(id));
    }

    @PostMapping
    @ApiOperation("添加护理计划")
    public ResponseResult<Void> add(@RequestBody NursingPlanDto dto) {
        nursingPlanService.add(dto);
        return ResponseResult.success();
    }

    @PutMapping
    @ApiOperation("更新护理计划")
    public ResponseResult<Void> update(@RequestBody NursingPlanDto dto) {
        nursingPlanService.update(dto);
        return ResponseResult.success();
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除护理计划")
    public ResponseResult<Void> delete(@PathVariable Long id) {
        nursingPlanService.delete(id);
        return ResponseResult.success();
    }

    @PutMapping("/{id}/status/{status}")
    @ApiOperation("修改护理计划状态")
    public ResponseResult<Void> updateStatus(@PathVariable Long id, @PathVariable Integer status) {
        nursingPlanService.updateStatus(id, status);
        return ResponseResult.success();
    }
}
