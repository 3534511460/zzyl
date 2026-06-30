package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.NursingLevelDto;
import com.zzyl.dto.NursingLevelPageQueryDto;
import com.zzyl.entity.NursingLevel;
import com.zzyl.mapper.NursingLevelMapper;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.NursingLevelVo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NursingLevelService extends ServiceImpl<NursingLevelMapper, NursingLevel> {

    public List<NursingLevel> listAll() {
        return lambdaQuery().orderByAsc(NursingLevel::getId).list();
    }

    public PageBean<NursingLevelVo> listByPage(NursingLevelPageQueryDto dto) {
        Page<NursingLevelVo> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        baseMapper.pageQuery(pager, dto);
        return PageBean.of(pager);
    }

    public NursingLevelVo findById(Long id) {
        NursingLevel level = super.getById(id);
        return BeanUtil.toBean(level, NursingLevelVo.class);
    }

    public void insert(NursingLevelDto dto) {
        NursingLevel level = BeanUtil.toBean(dto, NursingLevel.class);
        level.setCreateTime(LocalDateTime.now());
        level.setUpdateTime(LocalDateTime.now());
        level.setCreateBy(RequestHolder.getCurrentUserId());
        level.setUpdateBy(RequestHolder.getCurrentUserId());
        this.save(level);
    }

    public void update(NursingLevelDto dto) {
        NursingLevel level = BeanUtil.toBean(dto, NursingLevel.class);
        level.setUpdateTime(LocalDateTime.now());
        level.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(level);
    }

    public void delete(Long id) {
        this.removeById(id);
    }

    public void updateStatus(Long id, Integer status) {
        NursingLevel level = new NursingLevel();
        level.setId(id);
        level.setStatus(status);
        level.setUpdateTime(LocalDateTime.now());
        level.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(level);
    }
}
