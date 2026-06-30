package com.zzyl.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.NursingTaskPageQueryDto;
import com.zzyl.entity.NursingTask;
import com.zzyl.mapper.NursingTaskMapper;
import com.zzyl.vo.NursingTaskVo;
import cn.hutool.core.bean.BeanUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class NursingTaskService extends ServiceImpl<NursingTaskMapper, NursingTask> {

    public PageBean<NursingTaskVo> pageQuery(NursingTaskPageQueryDto dto) {
        Page<NursingTask> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        baseMapper.pageQuery(pager, dto);
        return PageBean.of(pager, NursingTaskVo.class);
    }

    public void executeTask(Long taskId, String estimatedServerTime, String mark, String taskImage) {
        NursingTask task = new NursingTask();
        task.setId(taskId);
        task.setStatus(2);
        task.setMark(mark);
        task.setTaskImage(taskImage);
        task.setRealServerTime(LocalDateTime.now());
        if (estimatedServerTime != null && !estimatedServerTime.isEmpty()) {
            task.setEstimatedServerTime(LocalDateTime.parse(estimatedServerTime));
        }
        task.setUpdateTime(LocalDateTime.now());
        this.updateById(task);
    }

    public void cancelTask(Long taskId, String reason) {
        NursingTask task = new NursingTask();
        task.setId(taskId);
        task.setStatus(3);
        task.setCancelReason(reason);
        task.setUpdateTime(LocalDateTime.now());
        this.updateById(task);
    }

    public void updateTime(Long taskId, String estimatedServerTime) {
        NursingTask task = new NursingTask();
        task.setId(taskId);
        task.setEstimatedServerTime(LocalDateTime.parse(estimatedServerTime));
        task.setUpdateTime(LocalDateTime.now());
        this.updateById(task);
    }

    public NursingTaskVo getTaskDetail(Long id) {
        NursingTask task = this.getById(id);
        return BeanUtil.toBean(task, NursingTaskVo.class);
    }
}
