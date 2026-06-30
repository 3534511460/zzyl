package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zzyl.dto.DevicePageQueryDto;
import com.zzyl.entity.Device;
import com.zzyl.vo.DeviceVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DeviceMapper extends BaseMapper<Device> {

    /**
     * 分页查询设备
     */
    Page<DeviceVo> pageQuery(Page<DeviceVo> pager, DevicePageQueryDto dto);

    /**
     * 查询设备详情
     */
    DeviceVo getDetailByIotId(String iotId);
}