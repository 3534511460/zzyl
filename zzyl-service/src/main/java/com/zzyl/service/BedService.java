package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.dto.BedDto;
import com.zzyl.entity.Bed;
import com.zzyl.mapper.BedMapper;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.BedVo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BedService extends ServiceImpl<BedMapper, Bed> {

    public List<Bed> getBedsByRoomId(Long roomId) {
        return lambdaQuery().eq(Bed::getRoomId, roomId).orderByAsc(Bed::getSort).list();
    }

    public BedVo getBedById(Long id) {
        Bed bed = this.getById(id);
        return BeanUtil.toBean(bed, BedVo.class);
    }

    public void addBed(BedDto bedDto) {
        Bed bed = BeanUtil.toBean(bedDto, Bed.class);
        bed.setCreateTime(LocalDateTime.now());
        bed.setUpdateTime(LocalDateTime.now());
        bed.setCreateBy(RequestHolder.getCurrentUserId());
        bed.setUpdateBy(RequestHolder.getCurrentUserId());
        this.save(bed);
    }

    public void updateBed(BedDto bedDto) {
        Bed bed = BeanUtil.toBean(bedDto, Bed.class);
        bed.setUpdateTime(LocalDateTime.now());
        bed.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(bed);
    }

    public void deleteBed(Long id) {
        this.removeById(id);
    }
}
