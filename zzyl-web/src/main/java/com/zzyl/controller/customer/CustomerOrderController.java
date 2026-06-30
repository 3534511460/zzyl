package com.zzyl.controller.customer;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.OrderDto;
import com.zzyl.dto.OrderPageQueryDto;
import com.zzyl.entity.Order;
import com.zzyl.service.OrderService;
import com.zzyl.vo.OrderVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Api(tags = "客户订单管理")
@RestController
@RequestMapping("/customer/orders")
@Slf4j
public class CustomerOrderController {

    @Autowired
    private OrderService orderService;

    @ApiOperation("提交订单")
    @PostMapping
    public ResponseResult<Order> submitOrder(@RequestBody OrderDto dto) {
        Order order = orderService.submitOrder(dto);
        return ResponseResult.success(order);
    }

    @ApiOperation("分页查询订单")
    @GetMapping("/order/page")
    public ResponseResult<PageBean<OrderVo>> pageQueryOrder4Customer(OrderPageQueryDto dto) {
        PageBean<OrderVo> pageBean = orderService.pageQueryOrder4Customer(dto);
        return ResponseResult.success(pageBean);
    }


    @ApiOperation("根据id查询订单详情")
    @GetMapping("/{orderId}")
    public ResponseResult<OrderVo> getSimpleOrderById(@PathVariable Long orderId) {
        OrderVo orderVo = orderService.getSimpleOrderById(orderId);
        return ResponseResult.success(orderVo);
    }

}




