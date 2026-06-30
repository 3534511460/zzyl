package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.AlertDataHandleDto;
import com.zzyl.dto.AlertDataPageQueryDto;
import com.zzyl.entity.AlertData;
import com.zzyl.mapper.AlertDataMapper;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.AlertDataVo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AlertDataService extends ServiceImpl<AlertDataMapper, AlertData> {

    public PageBean<AlertDataVo> pageQuery(AlertDataPageQueryDto dto) {
        Page<AlertData> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        lambdaQuery()
                .eq(dto.getStatus() != null, AlertData::getStatus, dto.getStatus())
                .like(dto.getDeviceName() != null, AlertData::getDeviceName, dto.getDeviceName())
                .orderByDesc(AlertData::getAlarmTime)
                .page(pager);
        return PageBean.of(pager, AlertDataVo.class);
    }

    public void handleAlertData(Long id, AlertDataHandleDto dto) {
        AlertData alertData = new AlertData();
        alertData.setId(id);
        alertData.setStatus(1);
        alertData.setProcessingResult(dto.getProcessingResult());
        alertData.setProcessingTime(LocalDateTime.now());
        alertData.setProcessorId(RequestHolder.getCurrentUserId());
        alertData.setUpdateTime(LocalDateTime.now());
        this.updateById(alertData);
    }
}
