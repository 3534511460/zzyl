package com.zzyl.controller.security;

import com.zzyl.base.ResponseResult;
import com.zzyl.dto.DeptDto;
import com.zzyl.entity.Dept;
import com.zzyl.service.DeptService;
import com.zzyl.vo.DeptVo;
import com.zzyl.vo.TreeVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Api(tags = "部门管理")
@RestController
@RequestMapping("/dept")
public class DeptController {

    @Autowired
    private DeptService deptService;

    @PostMapping("/tree")
    @ApiOperation(value = "部门树形", notes = "部门树形")
    public ResponseResult<TreeVo> deptTreeVo(@RequestBody DeptDto deptDto) {
        TreeVo treeVo = deptService.deptTreeVo(deptDto);
        return ResponseResult.success(treeVo);
    }

    @PostMapping("/list")
    @ApiOperation("部门列表")
    public ResponseResult<List<DeptVo>> getDeptList(@RequestBody DeptDto deptDto) {
        List<DeptVo> deptVoList = deptService.getDeptList(deptDto);
        return ResponseResult.success(deptVoList);
    }

    @PutMapping
    @ApiOperation("新增部门")
    public ResponseResult<Void> addDept(@RequestBody DeptDto dto) {
        Dept dept = Dept.builder()
                .deptNo(dto.getDeptNo())
                .deptName(dto.getDeptName())
                .parentDeptNo(dto.getParentDeptNo())
                .sortNo(dto.getSortNo())
                .dataState("0")
                .build();
        deptService.save(dept);
        return ResponseResult.success();
    }

    @PatchMapping
    @ApiOperation("编辑部门")
    public ResponseResult<Void> editDept(@RequestBody DeptDto dto) {
        Dept dept = deptService.getById(dto.getId());
        if (dept != null) {
            dept.setDeptName(dto.getDeptName());
            dept.setSortNo(dto.getSortNo());
            deptService.updateById(dept);
        }
        return ResponseResult.success();
    }

    @PatchMapping("/is_enable")
    @ApiOperation("启用/禁用部门")
    public ResponseResult<Void> isEnableDept(@RequestBody DeptDto dto) {
        Dept dept = new Dept();
        dept.setId(dto.getId());
        dept.setDataState(dto.getDataState());
        deptService.updateById(dept);
        return ResponseResult.success();
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除部门")
    public ResponseResult<Void> delDept(@PathVariable Long id) {
        deptService.removeById(id);
        return ResponseResult.success();
    }
}
