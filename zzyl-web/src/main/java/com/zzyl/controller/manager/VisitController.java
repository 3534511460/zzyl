package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.VisitDto;
import com.zzyl.dto.VisitPageQueryDto;
import com.zzyl.service.VisitService;
import com.zzyl.vo.VisitVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/visit")
@Api(tags = "来访管理")
public class VisitController {

    @Autowired
    private VisitService visitService;

    @GetMapping("/page")
    @ApiOperation("分页查询来访")
    public ResponseResult<PageBean<VisitVo>> pageQuery(VisitPageQueryDto dto) {
        return ResponseResult.success(visitService.pageQuery(dto));
    }

    @PostMapping
    @ApiOperation("添加来访")
    public ResponseResult<Void> add(@RequestBody VisitDto dto) {
        visitService.addVisit(dto);
        return ResponseResult.success();
    }

    @PutMapping("/{id}")
    @ApiOperation("更新来访")
    public ResponseResult<Void> update(@PathVariable Long id, @RequestBody VisitDto dto) {
        visitService.updateVisit(id, dto);
        return ResponseResult.success();
    }

    @GetMapping("/{id}")
    @ApiOperation("来访详情")
    public ResponseResult<VisitVo> detail(@PathVariable Long id) {
        return ResponseResult.success(visitService.getVisitDetail(id));
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除来访")
    public ResponseResult<Void> delete(@PathVariable Long id) {
        visitService.removeById(id);
        return ResponseResult.success();
    }
}
