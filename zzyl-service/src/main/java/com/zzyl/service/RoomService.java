package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.dto.RoomDto;
import com.zzyl.entity.Room;
import com.zzyl.mapper.RoomMapper;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.RoomVo;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RoomService extends ServiceImpl<RoomMapper, Room> {

    public List<RoomVo> getRoomVosByFloorId(Long floorId) {
        return baseMapper.getRoomVosByFloorId(floorId);
    }

    @SneakyThrows
    public List<RoomVo> getRoomVosWithDeviceByFloorId(Long floorId) {
        List<RoomVo> roomVoList = baseMapper.getRoomVosWithDeviceByFloorId(floorId);
        //TODO 遍历每个房间
        return roomVoList;
    }

    public List<RoomVo> getRoomsWithNurByFloorId(Long floorId) {
        return baseMapper.getRoomsWithNurByFloorId(floorId);
    }

    /**
     * 添加房间
     */
    public void addRoom(RoomDto roomDto) {
        Room room = BeanUtil.toBean(roomDto, Room.class);
        room.setCreateTime(LocalDateTime.now());
        room.setUpdateTime(LocalDateTime.now());
        room.setCreateBy(RequestHolder.getCurrentUserId());
        room.setUpdateBy(RequestHolder.getCurrentUserId());
        this.save(room);
    }

    /**
     * 删除房间
     */
    public void deleteRoom(Long id) {
        this.removeById(id);
    }

    /**
     * 获取房间信息
     */
    public RoomVo getRoom(Long id) {
        Room room = this.getById(id);
        return BeanUtil.toBean(room, RoomVo.class);
    }

    /**
     * 更新房间信息
     */
    public void updateRoom(RoomDto roomDto) {
        Room room = BeanUtil.toBean(roomDto, Room.class);
        room.setUpdateTime(LocalDateTime.now());
        room.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(room);
    }
}

