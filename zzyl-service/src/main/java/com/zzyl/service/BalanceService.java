package com.zzyl.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.BillPageQueryDto;
import com.zzyl.entity.Balance;
import com.zzyl.mapper.BalanceMapper;
import org.springframework.stereotype.Service;

@Service
public class BalanceService extends ServiceImpl<BalanceMapper, Balance> {

    public PageBean<Balance> pageQuery(BillPageQueryDto dto) {
        Page<Balance> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        lambdaQuery().orderByDesc(Balance::getCreateTime).page(pager);
        return PageBean.of(pager);
    }
}
