package com.zzyl.controller.customer;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.ReservationDto;
import com.zzyl.service.ReservationService;
import com.zzyl.vo.ReservationVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/customer/reservation")
@Api(tags = "客户预约管理")
@RequiredArgsConstructor
public class CustomerReservationController {

    final ReservationService reservationService;

    @ApiOperation("新增预约")
    @PostMapping
    public ResponseResult<Void> addReservation(@RequestBody ReservationDto dto) {
        reservationService.addReservation(dto);
        return ResponseResult.success();
    }

    @GetMapping("/page")
    @ApiOperation("分页查询预约")
    public ResponseResult<PageBean<ReservationVo>> pageQueryCustomerReservation(Integer pageNum, Integer pageSize, Integer status) {
        PageBean<ReservationVo> pageBean = reservationService.pageQueryCustomerReservation(pageNum, pageSize, status);
        return ResponseResult.success(pageBean);
    }

    @PutMapping("/{id}/cancel")
    @ApiOperation("取消预约")
    public ResponseResult<Void> cancelReservation(@PathVariable Long id) {
        reservationService.cancelReservation(id);
        return ResponseResult.success();
    }
}
