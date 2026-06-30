package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.RetreatApplyDto;
import com.zzyl.dto.RetreatPageQueryDto;
import com.zzyl.entity.Retreat;
import com.zzyl.mapper.RetreatMapper;
import com.zzyl.vo.RetreatDetailVo;
import com.zzyl.vo.RetreatPageQueryVo;
import org.springframework.stereotype.Service;

@Service
public class RetreatService extends ServiceImpl<RetreatMapper, Retreat> {

    public PageBean<RetreatPageQueryVo> pageQuery(RetreatPageQueryDto dto) {
        Page<RetreatPageQueryVo> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        this.baseMapper.pageQuery(pager, dto);
        return PageBean.of(pager, RetreatPageQueryVo.class);
    }

    public RetreatDetailVo getDetail(Long id) {
        Retreat retreat = this.getById(id);
        return BeanUtil.toBean(retreat, RetreatDetailVo.class);
    }

    public void apply(RetreatApplyDto dto) {
        Retreat retreat = BeanUtil.toBean(dto, Retreat.class);
        this.save(retreat);
    }
}
