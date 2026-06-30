package com.zzyl.controller.security;

import com.zzyl.base.ResponseResult;
import com.zzyl.dto.ResourceDto;
import com.zzyl.service.ResourceService;
import com.zzyl.vo.MenuVo;
import com.zzyl.vo.ResourceVo;
import com.zzyl.vo.TreeVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/resource")
@Api(tags = "资源管理")
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    @GetMapping("/menus")
    @ApiOperation("我的菜单")
    public ResponseResult<List<MenuVo>> getMyMenus() {
        List<MenuVo> menus = resourceService.getMyMenus();
        return ResponseResult.success(menus);
    }

    @ApiOperation("资源列表")
    @PostMapping("/list")
    public ResponseResult<List<ResourceVo>> getAllResource(@RequestBody ResourceDto dto) {
        List<ResourceVo> list = resourceService.getAllResource(dto);
        return ResponseResult.success(list);
    }


    @ApiOperation("资源树形")
    @PostMapping("/tree")
    public ResponseResult<TreeVo> getResourceTree(@RequestBody ResourceDto dto) {
        TreeVo treeVo = resourceService.getResourceTree(dto);
        return ResponseResult.success(treeVo);
    }


    @ApiOperation("资源添加")
    @PutMapping
    public ResponseResult<Void> addResource(@RequestBody ResourceDto dto) {
        resourceService.addResource(dto);
        return ResponseResult.success();
    }

    @ApiOperation("删除菜单")
    @DeleteMapping("/{resourceNo}")
    public ResponseResult<Void> deleteResource(@PathVariable String resourceNo) {
        resourceService.deleteResource(resourceNo);
        return ResponseResult.success();
    }

    @PatchMapping
    @ApiOperation("资源修改")
    public ResponseResult<Void> updateResource(@RequestBody ResourceDto resourceDto) {
        resourceService.updateResource(resourceDto);
        return ResponseResult.success();
    }

    @ApiOperation("启用禁用")
    @PostMapping("/enable")
    public ResponseResult<Void> isEnable(@RequestBody ResourceDto resourceDto) {
        resourceService.isEnable(resourceDto);
        return ResponseResult.success();
    }

    @GetMapping("/myButten/test")
    @ApiOperation("获取按钮权限")
    public ResponseResult<List<String>> getMyButtons() {
        List<ResourceVo> list = resourceService.getAllResource(ResourceDto.builder().resourceType("r").dataState("0").build());
        List<String> buttons = list.stream().map(ResourceVo::getLabel).toList();
        return ResponseResult.success(buttons);
    }

}
