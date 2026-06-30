package com.zzyl.service;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.OrderDto;
import com.zzyl.dto.OrderPageQueryDto;
import com.zzyl.entity.Order;
import com.zzyl.mapper.OrderMapper;
import com.zzyl.utils.JwtUtil;
import com.zzyl.vo.OrderVo;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;
import java.util.Date;

@Service
public class OrderService extends ServiceImpl<OrderMapper, Order> {

    /**
     * 提交订单
     */
    public Order submitOrder(OrderDto dto) {
        //获取会员id
        //从请求头中获取令牌（会员id）
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String token = request.getHeader("Authorization");
        Claims map = JwtUtil.parseJWT(token);
        Long memberId = map.get("id", Long.class);

        Order order = Order.builder()
                .orderNo("DD" + DateUtil.format(new Date(), "yyyyMMddHHmmssSSS")) //订单号
                .paymentStatus(1) //付款状态,1.未付 2已付 3已关闭
                .amount(dto.getAmount()) //订单金额
                .memberId(memberId) //会员id
                .projectId(dto.getProjectId()) //护理项目id
                .elderId(dto.getElderId()) //老人id
                .estimatedArrivalTime(dto.getEstimatedArrivalTime()) //预计到达时间
                .status(0) //订单状态 0待支付 1待执行 2已执行 3已完成 4已关闭 5已退款
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .createBy(memberId)
                .updateBy(memberId)
                .remark(dto.getRemark())
                .build();
        this.save(order);

        return order;
    }

    /**
     * 小程序端分页查询订单
     */
    public PageBean<OrderVo> pageQueryOrder4Customer(OrderPageQueryDto dto) {
        //获取会员id
        //从请求头中获取令牌（会员id）
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String token = request.getHeader("Authorization");
        Claims map = JwtUtil.parseJWT(token);
        Long memberId = map.get("id", Long.class);

        Page<OrderVo> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        //一定要设置会员id
        dto.setMemberId(memberId);

        this.baseMapper.simplePageQuery(pager, dto);
        return PageBean.of(pager);
    }

    /**
     * 根据id查询订单详情
     */
    public OrderVo getSimpleOrderById(Long orderId) {
        return this.baseMapper.getSimpleOrderById(orderId);
    }

    /**
     * 管理端订单分页条件查询
     */
    public PageBean<OrderVo> pageQueryOrder4Admin(OrderPageQueryDto dto) {
        Page<OrderVo> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        this.baseMapper.pageQuery(pager, dto);
        return PageBean.of(pager);
    }

    public OrderVo getOrderById(Long orderId) {
        return this.baseMapper.getOrderById(orderId);
    }

    public void cancelOrder(Long orderId, String reason) {
        Order order = new Order();
        order.setId(orderId);
        order.setStatus(4);
        order.setRemark(reason);
        order.setUpdateTime(LocalDateTime.now());
        this.updateById(order);
    }
}

