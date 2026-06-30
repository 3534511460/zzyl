package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.BillPageQueryDto;
import com.zzyl.dto.PrepaidRechargeRecordDto;
import com.zzyl.entity.PrepaidRechargeRecord;
import com.zzyl.mapper.PrepaidRechargeRecordMapper;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.PrepaidRechargeRecordVo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PrepaidRechargeRecordService extends ServiceImpl<PrepaidRechargeRecordMapper, PrepaidRechargeRecord> {

    public PageBean<PrepaidRechargeRecordVo> pageQuery(BillPageQueryDto dto) {
        Page<PrepaidRechargeRecord> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        lambdaQuery().orderByDesc(PrepaidRechargeRecord::getCreateTime).page(pager);
        return PageBean.of(pager, PrepaidRechargeRecordVo.class);
    }

    public void createRecharge(PrepaidRechargeRecordDto dto) {
        PrepaidRechargeRecord record = BeanUtil.toBean(dto, PrepaidRechargeRecord.class);
        record.setCreateTime(LocalDateTime.now());
        record.setUpdateTime(LocalDateTime.now());
        record.setCreateBy(RequestHolder.getCurrentUserId());
        record.setUpdateBy(RequestHolder.getCurrentUserId());
        this.save(record);
    }
}
