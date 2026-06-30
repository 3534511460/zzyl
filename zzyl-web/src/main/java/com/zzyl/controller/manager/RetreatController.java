package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.RetreatApplyDto;
import com.zzyl.dto.RetreatPageQueryDto;
import com.zzyl.service.RetreatService;
import com.zzyl.vo.RetreatDetailVo;
import com.zzyl.vo.RetreatPageQueryVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/retreat")
@Api(tags = "退住管理相关接口")
public class RetreatController {

    @Autowired
    private RetreatService retreatService;

    @ApiOperation(value = "分页查询")
    @GetMapping("/pageQuery")
    public ResponseResult<PageBean<RetreatPageQueryVo>> pageQuery(RetreatPageQueryDto dto) {
        PageBean<RetreatPageQueryVo> pageBean = retreatService.pageQuery(dto);
        return ResponseResult.success(pageBean);
    }

    @GetMapping("/detail/{id}")
    @ApiOperation("退住详情")
    public ResponseResult<RetreatDetailVo> detail(@PathVariable Long id) {
        return ResponseResult.success(retreatService.getDetail(id));
    }

    @PostMapping("/apply")
    @ApiOperation("申请退住")
    public ResponseResult<Void> apply(@RequestBody RetreatApplyDto dto) {
        retreatService.apply(dto);
        return ResponseResult.success();
    }
}
