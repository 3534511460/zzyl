package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.CheckInApplyDto;
import com.zzyl.dto.CheckInPageQueryDto;
import com.zzyl.entity.CheckIn;
import com.zzyl.mapper.CheckInMapper;
import com.zzyl.vo.CheckInDetailVo;
import com.zzyl.vo.CheckInPageQueryVo;
import org.springframework.stereotype.Service;

@Service
public class CheckInService extends ServiceImpl<CheckInMapper, CheckIn> {

    public PageBean<CheckInPageQueryVo> pageQuery(CheckInPageQueryDto dto) {
        dto.setStatus(0);
        Page<CheckInPageQueryVo> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        this.baseMapper.pageQuery(pager, dto);
        return PageBean.of(pager);
    }

    public void apply(CheckInApplyDto dto) {
        CheckIn checkIn = BeanUtil.toBean(dto, CheckIn.class);
        checkIn.setStatus(0);
        this.save(checkIn);
    }

    public CheckInDetailVo getDetail(Long id) {
        CheckIn checkIn = this.getById(id);
        return BeanUtil.toBean(checkIn, CheckInDetailVo.class);
    }
}
