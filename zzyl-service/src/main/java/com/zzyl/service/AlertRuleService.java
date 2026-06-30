package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.AlertRuleDto;
import com.zzyl.dto.AlertRuleQueryDto;
import com.zzyl.entity.AlertRule;
import com.zzyl.mapper.AlertRuleMapper;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.AlertRuleVo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AlertRuleService extends ServiceImpl<AlertRuleMapper, AlertRule> {

    public PageBean<AlertRuleVo> pageQuery(AlertRuleQueryDto dto) {
        Page<AlertRule> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        lambdaQuery()
                .eq(dto.getStatus() != null, AlertRule::getStatus, dto.getStatus())
                .like(dto.getAlertRuleName() != null, AlertRule::getAlertRuleName, dto.getAlertRuleName())
                .orderByDesc(AlertRule::getCreateTime)
                .page(pager);
        return PageBean.of(pager, AlertRuleVo.class);
    }

    public void createRule(AlertRuleDto dto) {
        AlertRule rule = BeanUtil.toBean(dto, AlertRule.class);
        rule.setCreateTime(LocalDateTime.now());
        rule.setUpdateTime(LocalDateTime.now());
        rule.setCreateBy(RequestHolder.getCurrentUserId());
        rule.setUpdateBy(RequestHolder.getCurrentUserId());
        this.save(rule);
    }

    public void updateRule(Long id, AlertRuleDto dto) {
        AlertRule rule = BeanUtil.toBean(dto, AlertRule.class);
        rule.setId(id);
        rule.setUpdateTime(LocalDateTime.now());
        rule.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(rule);
    }

    public void deleteRule(Long id) {
        this.removeById(id);
    }

    public void updateStatus(Long id, Integer status) {
        AlertRule rule = new AlertRule();
        rule.setId(id);
        rule.setStatus(status);
        rule.setUpdateTime(LocalDateTime.now());
        rule.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(rule);
    }

    public AlertRuleVo findById(Long id) {
        AlertRule rule = super.getById(id);
        return BeanUtil.toBean(rule, AlertRuleVo.class);
    }
}
