package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.VisitDto;
import com.zzyl.dto.VisitPageQueryDto;
import com.zzyl.entity.Visit;
import com.zzyl.mapper.VisitMapper;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.VisitVo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class VisitService extends ServiceImpl<VisitMapper, Visit> {

    public PageBean<VisitVo> pageQuery(VisitPageQueryDto dto) {
        Page<VisitVo> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        this.baseMapper.pageQuery(pager, dto);
        return PageBean.of(pager, VisitVo.class);
    }

    public void addVisit(VisitDto dto) {
        Visit visit = BeanUtil.toBean(dto, Visit.class);
        visit.setCreateTime(LocalDateTime.now());
        visit.setUpdateTime(LocalDateTime.now());
        visit.setCreateBy(RequestHolder.getCurrentUserId());
        visit.setUpdateBy(RequestHolder.getCurrentUserId());
        this.save(visit);
    }

    public void updateVisit(Long id, VisitDto dto) {
        Visit visit = BeanUtil.toBean(dto, Visit.class);
        visit.setId(id);
        visit.setUpdateTime(LocalDateTime.now());
        visit.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(visit);
    }

    public VisitVo getVisitDetail(Long id) {
        Visit visit = this.getById(id);
        return BeanUtil.toBean(visit, VisitVo.class);
    }
}
