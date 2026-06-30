package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.NursingLevelDto;
import com.zzyl.dto.NursingLevelPageQueryDto;
import com.zzyl.entity.NursingLevel;
import com.zzyl.service.NursingLevelService;
import com.zzyl.vo.NursingLevelVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nursingLevel")
@Api(tags = "护理等级管理")
@Slf4j
public class NursingLevelController {

    @Autowired
    private NursingLevelService nursingLevelService;

    @GetMapping("/listAll")
    @ApiOperation("查询所有护理等级")
    public ResponseResult<List<NursingLevel>> listAll() {
        return ResponseResult.success(nursingLevelService.listAll());
    }

    @GetMapping("/listByPage")
    @ApiOperation("分页查询护理等级")
    public ResponseResult<PageBean<NursingLevelVo>> listByPage(NursingLevelPageQueryDto dto) {
        return ResponseResult.success(nursingLevelService.listByPage(dto));
    }

    @GetMapping("/{id}")
    @ApiOperation("获取护理等级详情")
    public ResponseResult<NursingLevelVo> getById(@PathVariable Long id) {
        return ResponseResult.success(nursingLevelService.findById(id));
    }

    @PostMapping("/insert")
    @ApiOperation("添加护理等级")
    public ResponseResult<Void> insert(@RequestBody NursingLevelDto dto) {
        nursingLevelService.insert(dto);
        return ResponseResult.success();
    }

    @PutMapping("/update")
    @ApiOperation("更新护理等级")
    public ResponseResult<Void> update(@RequestBody NursingLevelDto dto) {
        nursingLevelService.update(dto);
        return ResponseResult.success();
    }

    @DeleteMapping("/delete/{id}")
    @ApiOperation("删除护理等级")
    public ResponseResult<Void> delete(@PathVariable Long id) {
        nursingLevelService.delete(id);
        return ResponseResult.success();
    }

    @PutMapping("/{id}/status/{status}")
    @ApiOperation("修改护理等级状态")
    public ResponseResult<Void> updateStatus(@PathVariable Long id, @PathVariable Integer status) {
        nursingLevelService.updateStatus(id, status);
        return ResponseResult.success();
    }
}
