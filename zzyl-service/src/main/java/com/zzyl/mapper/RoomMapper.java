package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zzyl.entity.Room;
import com.zzyl.vo.RoomVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RoomMapper extends BaseMapper<Room> {

    List<RoomVo> getRoomVosByFloorId(Long floorId);

    List<RoomVo> getRoomVosWithDeviceByFloorId(Long floorId);

    List<RoomVo> getRoomsWithNurByFloorId(Long floorId);
}


