package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.NursingProjectDto;
import com.zzyl.dto.NursingProjectPageQueryDto;
import com.zzyl.entity.NursingProject;
import com.zzyl.service.NursingProjectService;
import com.zzyl.vo.NursingProjectVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/nursing_project")
@Api(tags = "护理项目管理")
public class NursingProjectController {

    @Autowired
    private NursingProjectService nursingProjectService;

    @GetMapping("/all")
    @ApiOperation("查询所有护理项目")
    public ResponseResult<List<NursingProject>> getAll() {
        return ResponseResult.success(nursingProjectService.getAll());
    }

    @GetMapping
    @ApiOperation("分页查询护理项目")
    public ResponseResult<PageBean<NursingProjectVo>> listByPage(NursingProjectPageQueryDto dto) {
        return ResponseResult.success(nursingProjectService.listByPage(dto));
    }

    @GetMapping("/{id}")
    @ApiOperation("获取护理项目详情")
    public ResponseResult<NursingProjectVo> getById(@PathVariable Long id) {
        return ResponseResult.success(nursingProjectService.findById(id));
    }

    @PostMapping
    @ApiOperation("添加护理项目")
    public ResponseResult<Void> add(@RequestBody NursingProjectDto dto) {
        nursingProjectService.add(dto);
        return ResponseResult.success();
    }

    @PutMapping
    @ApiOperation("更新护理项目")
    public ResponseResult<Void> update(@RequestBody NursingProjectDto dto) {
        nursingProjectService.update(dto);
        return ResponseResult.success();
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除护理项目")
    public ResponseResult<Void> delete(@PathVariable Long id) {
        nursingProjectService.delete(id);
        return ResponseResult.success();
    }

    @PutMapping("/{id}/status/{status}")
    @ApiOperation("修改护理项目状态")
    public ResponseResult<Void> updateStatus(@PathVariable Long id, @PathVariable Integer status) {
        nursingProjectService.updateStatus(id, status);
        return ResponseResult.success();
    }
}
