package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zzyl.dto.ContractPageQueryDto;
import com.zzyl.entity.Contract;
import com.zzyl.vo.ContractVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ContractMapper extends BaseMapper<Contract> {

    Page<ContractVo> pageQuery(Page<ContractVo> pager, ContractPageQueryDto dto);
}

