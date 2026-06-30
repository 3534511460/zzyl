package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.DeviceDto;
import com.zzyl.dto.DevicePageQueryDto;
import com.zzyl.entity.Device;
import com.zzyl.mapper.DeviceMapper;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.DeviceVo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeviceService extends ServiceImpl<DeviceMapper, Device> {

    public List<Device> getAllProducts() {
        return lambdaQuery().select(Device::getProductKey, Device::getProductName)
                .groupBy(Device::getProductKey, Device::getProductName)
                .list();
    }

    public PageBean<DeviceVo> pageQuery(DevicePageQueryDto dto) {
        Page<DeviceVo> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        baseMapper.pageQuery(pager, dto);
        return PageBean.of(pager);
    }

    public void registerDevice(DeviceDto dto) {
        Device device = BeanUtil.toBean(dto, Device.class);
        device.setCreateTime(LocalDateTime.now());
        device.setUpdateTime(LocalDateTime.now());
        device.setCreateBy(RequestHolder.getCurrentUserId());
        device.setUpdateBy(RequestHolder.getCurrentUserId());
        this.save(device);
    }

    public void updateDevice(DeviceDto dto) {
        Device device = BeanUtil.toBean(dto, Device.class);
        device.setUpdateTime(LocalDateTime.now());
        device.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(device);
    }

    public void deleteDevice(Long id) {
        this.removeById(id);
    }

    public DeviceVo getDetail(Long id) {
        Device device = this.getById(id);
        return BeanUtil.toBean(device, DeviceVo.class);
    }

    public void syncProductList() {
        // Sync products from IoT platform - placeholder for actual implementation
    }

    public void openDoor(Long id) {
        // Open door via IoT - placeholder for actual implementation
    }
}
