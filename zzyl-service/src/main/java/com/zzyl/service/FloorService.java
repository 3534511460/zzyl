package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.dto.FloorDto;
import com.zzyl.entity.Floor;
import com.zzyl.mapper.FloorMapper;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.FloorVo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FloorService extends ServiceImpl<FloorMapper, Floor> {

    public List<FloorVo> getAllFloorsWithNur() {
        return baseMapper.getAllFloorsWithNur();
    }

    public List<FloorVo> getAllWithRoomAndBed() {
        return baseMapper.getAllWithRoomAndBed();
    }

    public List<FloorVo> getRoomAndBedByBedStatus(Integer status) {
        return baseMapper.getRoomAndBedByBedStatus(status);
    }

    //增加楼层
    public void addFloor(FloorDto floorDto) {
        Floor floor = BeanUtil.toBean(floorDto, Floor.class);
        floor.setCreateTime(LocalDateTime.now());
        floor.setUpdateTime(LocalDateTime.now());
        floor.setCreateBy(RequestHolder.getCurrentUserId());
        floor.setUpdateBy(RequestHolder.getCurrentUserId());
        this.save(floor);
    }


    //通过ID删除楼层
    public void deleteFloor(Long id) {
        this.removeById(id);
    }


    //更新楼层信息
    public void updateFloor(FloorDto floorDto) {
        Floor floor = BeanUtil.toBean(floorDto, Floor.class);
        floor.setUpdateTime(LocalDateTime.now());
        floor.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(floor);
    }
}
