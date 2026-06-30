package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.HealthAssessmentDto;
import com.zzyl.entity.HealthAssessment;
import com.zzyl.mapper.HealthAssessmentMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class HealthAssessmentService extends ServiceImpl<HealthAssessmentMapper, HealthAssessment> {

    public PageBean<HealthAssessment> pageQuery(HealthAssessmentDto dto) {
        Page<HealthAssessment> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        lambdaQuery()
                .orderByDesc(HealthAssessment::getCreateTime)
                .page(pager);
        return PageBean.of(pager);
    }

    public HealthAssessment getDetail(Long id) {
        return this.getById(id);
    }

    public void saveAssessment(HealthAssessmentDto dto, MultipartFile file) {
        HealthAssessment assessment = BeanUtil.toBean(dto, HealthAssessment.class);
        this.save(assessment);
    }
}
