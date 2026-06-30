package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zzyl.dto.OrderPageQueryDto;
import com.zzyl.entity.Order;
import com.zzyl.vo.OrderVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {

    Page<OrderVo> pageQuery(Page<OrderVo> pager, OrderPageQueryDto dto);

    OrderVo getOrderById(Long orderId);

    Page<OrderVo> simplePageQuery(Page<OrderVo> pager, OrderPageQueryDto dto);

    OrderVo getSimpleOrderById(Long orderId);
}


