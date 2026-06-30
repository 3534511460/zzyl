package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.dto.RoomTypeDto;
import com.zzyl.entity.RoomType;
import com.zzyl.mapper.RoomTypeMapper;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.RoomTypeVo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RoomTypeService extends ServiceImpl<RoomTypeMapper, RoomType> {

    public List<RoomTypeVo> getAllRoomTypes() {
        return baseMapper.getAllRoomTypes();
    }

    public List<RoomType> getByStatus(Integer status) {
        return lambdaQuery().eq(RoomType::getStatus, status).list();
    }

    public List<RoomType> getByTypeName(String typeName) {
        return lambdaQuery().like(RoomType::getName, typeName).list();
    }

    public RoomTypeVo getRoomTypeById(Long id) {
        RoomType roomType = this.getById(id);
        return BeanUtil.toBean(roomType, RoomTypeVo.class);
    }

    public void addRoomType(RoomTypeDto dto) {
        RoomType roomType = BeanUtil.toBean(dto, RoomType.class);
        roomType.setCreateTime(LocalDateTime.now());
        roomType.setUpdateTime(LocalDateTime.now());
        roomType.setCreateBy(RequestHolder.getCurrentUserId());
        roomType.setUpdateBy(RequestHolder.getCurrentUserId());
        this.save(roomType);
    }

    public void updateRoomType(Long id, RoomTypeDto dto) {
        RoomType roomType = BeanUtil.toBean(dto, RoomType.class);
        roomType.setId(id);
        roomType.setUpdateTime(LocalDateTime.now());
        roomType.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(roomType);
    }

    public void deleteRoomType(Long id) {
        this.removeById(id);
    }

    public void updateStatus(Long id, Integer status) {
        RoomType roomType = new RoomType();
        roomType.setId(id);
        roomType.setStatus(status);
        roomType.setUpdateTime(LocalDateTime.now());
        roomType.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(roomType);
    }
}
