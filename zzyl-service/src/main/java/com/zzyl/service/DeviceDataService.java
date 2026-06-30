package com.zzyl.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.DeviceDataPageReqDto;
import com.zzyl.entity.DeviceData;
import com.zzyl.mapper.DeviceDataMapper;
import com.zzyl.vo.DeviceDataVo;
import org.springframework.stereotype.Service;

@Service
public class DeviceDataService extends ServiceImpl<DeviceDataMapper, DeviceData> {

    public PageBean<DeviceDataVo> pageQuery(DeviceDataPageReqDto dto) {
        Page<DeviceData> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        lambdaQuery()
                .eq(dto.getProductKey() != null, DeviceData::getProductKey, dto.getProductKey())
                .eq(dto.getIotId() != null, DeviceData::getIotId, dto.getIotId())
                .like(dto.getDeviceName() != null, DeviceData::getDeviceName, dto.getDeviceName())
                .orderByDesc(DeviceData::getAlarmTime)
                .page(pager);
        return PageBean.of(pager, DeviceDataVo.class);
    }
}
