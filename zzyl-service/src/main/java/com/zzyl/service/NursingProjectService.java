package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.NursingProjectDto;
import com.zzyl.dto.NursingProjectPageQueryDto;
import com.zzyl.entity.NursingProject;
import com.zzyl.mapper.NursingProjectMapper;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.NursingProjectVo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NursingProjectService extends ServiceImpl<NursingProjectMapper, NursingProject> {

    public List<NursingProject> getAll() {
        return lambdaQuery().orderByAsc(NursingProject::getOrderNo).list();
    }

    public PageBean<NursingProjectVo> listByPage(NursingProjectPageQueryDto dto) {
        Page<NursingProject> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        lambdaQuery()
                .eq(dto.getStatus() != null, NursingProject::getStatus, dto.getStatus())
                .like(dto.getName() != null, NursingProject::getName, dto.getName())
                .orderByAsc(NursingProject::getOrderNo)
                .page(pager);
        return PageBean.of(pager, NursingProjectVo.class);
    }

    public NursingProjectVo findById(Long id) {
        NursingProject project = super.getById(id);
        return BeanUtil.toBean(project, NursingProjectVo.class);
    }

    public void add(NursingProjectDto dto) {
        NursingProject project = BeanUtil.toBean(dto, NursingProject.class);
        project.setCreateTime(LocalDateTime.now());
        project.setUpdateTime(LocalDateTime.now());
        project.setCreateBy(RequestHolder.getCurrentUserId());
        project.setUpdateBy(RequestHolder.getCurrentUserId());
        this.save(project);
    }

    public void update(NursingProjectDto dto) {
        NursingProject project = BeanUtil.toBean(dto, NursingProject.class);
        project.setUpdateTime(LocalDateTime.now());
        project.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(project);
    }

    public void delete(Long id) {
        this.removeById(id);
    }

    public void updateStatus(Long id, Integer status) {
        NursingProject project = new NursingProject();
        project.setId(id);
        project.setStatus(status);
        project.setUpdateTime(LocalDateTime.now());
        project.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(project);
    }
}
