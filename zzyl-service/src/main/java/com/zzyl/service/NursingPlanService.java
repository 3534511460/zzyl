package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.NursingPlanDto;
import com.zzyl.dto.NursingPlanPageQueryDto;
import com.zzyl.entity.NursingPlan;
import com.zzyl.entity.NursingProjectPlan;
import com.zzyl.mapper.NursingPlanMapper;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.NursingPlanVo;
import com.zzyl.vo.NursingProjectPlanVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NursingPlanService extends ServiceImpl<NursingPlanMapper, NursingPlan> {

    @Autowired
    private NursingProjectPlanService nursingProjectPlanService;

    public List<NursingPlanVo> getAll() {
        List<NursingPlan> plans = lambdaQuery().orderByAsc(NursingPlan::getSortNo).list();
        List<NursingPlanVo> vos = BeanUtil.copyToList(plans, NursingPlanVo.class);
        vos.forEach(vo -> {
            List<NursingProjectPlan> projectPlans = nursingProjectPlanService.lambdaQuery()
                    .eq(NursingProjectPlan::getPlanId, vo.getId())
                    .list();
            vo.setProjectPlans(BeanUtil.copyToList(projectPlans, NursingProjectPlanVo.class));
        });
        return vos;
    }

    public PageBean<NursingPlanVo> search(NursingPlanPageQueryDto dto) {
        Page<NursingPlan> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        lambdaQuery()
                .like(dto.getName() != null, NursingPlan::getPlanName, dto.getName())
                .eq(dto.getStatus() != null, NursingPlan::getStatus, dto.getStatus())
                .orderByAsc(NursingPlan::getSortNo)
                .page(pager);
        return PageBean.of(pager, NursingPlanVo.class);
    }

    public NursingPlanVo findById(Long id) {
        NursingPlan plan = super.getById(id);
        NursingPlanVo vo = BeanUtil.toBean(plan, NursingPlanVo.class);
        List<NursingProjectPlan> projectPlans = nursingProjectPlanService.lambdaQuery()
                .eq(NursingProjectPlan::getPlanId, id)
                .list();
        vo.setProjectPlans(BeanUtil.copyToList(projectPlans, NursingProjectPlanVo.class));
        return vo;
    }

    public void add(NursingPlanDto dto) {
        NursingPlan plan = BeanUtil.toBean(dto, NursingPlan.class);
        plan.setCreateTime(LocalDateTime.now());
        plan.setUpdateTime(LocalDateTime.now());
        plan.setCreateBy(RequestHolder.getCurrentUserId());
        plan.setUpdateBy(RequestHolder.getCurrentUserId());
        this.save(plan);

        if (dto.getProjectPlans() != null) {
            dto.getProjectPlans().forEach(pp -> {
                NursingProjectPlan projectPlan = BeanUtil.toBean(pp, NursingProjectPlan.class);
                projectPlan.setPlanId(plan.getId());
                nursingProjectPlanService.save(projectPlan);
            });
        }
    }

    public void update(NursingPlanDto dto) {
        NursingPlan plan = BeanUtil.toBean(dto, NursingPlan.class);
        plan.setUpdateTime(LocalDateTime.now());
        plan.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(plan);

        if (dto.getProjectPlans() != null) {
            nursingProjectPlanService.lambdaUpdate()
                    .eq(NursingProjectPlan::getPlanId, dto.getId())
                    .remove();
            dto.getProjectPlans().forEach(pp -> {
                NursingProjectPlan projectPlan = BeanUtil.toBean(pp, NursingProjectPlan.class);
                projectPlan.setPlanId(dto.getId());
                nursingProjectPlanService.save(projectPlan);
            });
        }
    }

    public void delete(Long id) {
        nursingProjectPlanService.lambdaUpdate()
                .eq(NursingProjectPlan::getPlanId, id)
                .remove();
        this.removeById(id);
    }

    public void updateStatus(Long id, Integer status) {
        NursingPlan plan = new NursingPlan();
        plan.setId(id);
        plan.setStatus(status);
        plan.setUpdateTime(LocalDateTime.now());
        plan.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(plan);
    }
}
