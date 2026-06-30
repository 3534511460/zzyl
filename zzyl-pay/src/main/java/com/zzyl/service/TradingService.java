package com.zzyl.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.entity.Trading;
import com.zzyl.mapper.TradingMapper;
import org.springframework.stereotype.Service;

/**
 * 交易订单表 服务类
 */
@Service
public class TradingService extends ServiceImpl<TradingMapper, Trading> {

}
