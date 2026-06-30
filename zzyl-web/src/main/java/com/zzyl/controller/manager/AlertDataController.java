package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.AlertDataHandleDto;
import com.zzyl.dto.AlertDataPageQueryDto;
import com.zzyl.service.AlertDataService;
import com.zzyl.vo.AlertDataVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/alert-data")
@Api(tags = "报警数据相关接口")
@RequiredArgsConstructor
public class AlertDataController {

    private final AlertDataService alertDataService;

    @GetMapping("/pageQuery")
    @ApiOperation("分页查询报警数据")
    public ResponseResult<PageBean<AlertDataVo>> pageQuery(AlertDataPageQueryDto dto) {
        return ResponseResult.success(alertDataService.pageQuery(dto));
    }

    @PutMapping("/handleAlertData/{id}")
    @ApiOperation("处理报警数据")
    public ResponseResult<Void> handleAlertData(@PathVariable Long id, @RequestBody AlertDataHandleDto dto) {
        alertDataService.handleAlertData(id, dto);
        return ResponseResult.success();
    }
}
