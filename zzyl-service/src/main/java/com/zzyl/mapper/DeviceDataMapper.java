package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zzyl.dto.DeviceDataPageReqDto;
import com.zzyl.entity.DeviceData;
import com.zzyl.vo.DeviceDataGraphVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DeviceDataMapper extends BaseMapper<DeviceData> {

    /**
     * 按天统计查询指标数据
     */
    List<DeviceDataGraphVo> queryDeviceDataListByDay(DeviceDataPageReqDto dto);

    /**
     * 按周统计查询指标数据
     */
    List<DeviceDataGraphVo> queryDeviceDataListByWeek(DeviceDataPageReqDto dto);
}