package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.ContractPageQueryDto;
import com.zzyl.entity.Contract;
import com.zzyl.mapper.ContractMapper;
import com.zzyl.vo.ContractVo;
import org.springframework.stereotype.Service;

@Service
public class ContractService extends ServiceImpl<ContractMapper, Contract> {

    public PageBean<ContractVo> pageQuery(ContractPageQueryDto dto) {
        Page<ContractVo> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        this.baseMapper.pageQuery(pager, dto);
        return PageBean.of(pager);
    }

    public ContractVo findById(Long id) {
        Contract contract = super.getById(id);
        return BeanUtil.toBean(contract, ContractVo.class);
    }
}
