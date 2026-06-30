package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.ReservationDto;
import com.zzyl.dto.ReservationQueryDto;
import com.zzyl.service.ReservationService;
import com.zzyl.vo.ReservationVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservation")
@Api(tags = "预约管理相关接口")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @GetMapping("/page")
    @ApiOperation("分页查询预约")
    public ResponseResult<PageBean<ReservationVo>> pageQuery(ReservationQueryDto dto) {
        return ResponseResult.success(reservationService.pageQuery4Admin(dto));
    }

    @ApiOperation("到院处理")
    @PutMapping("/{id}/visit")
    public ResponseResult<Void> handleArrive(@PathVariable Long id, Long time) {
        reservationService.handleArrive(id);
        return ResponseResult.success();
    }
}
