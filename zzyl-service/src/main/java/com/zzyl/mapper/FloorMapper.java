package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zzyl.entity.Floor;
import com.zzyl.vo.FloorVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FloorMapper extends BaseMapper<Floor> {

    List<FloorVo> getAllFloorsWithNur();

    List<FloorVo> getAllWithRoomAndBed();

    List<FloorVo> getRoomAndBedByBedStatus(Integer status);
}
