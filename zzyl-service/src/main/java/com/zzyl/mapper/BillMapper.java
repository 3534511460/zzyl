package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zzyl.dto.BillPageQueryDto;
import com.zzyl.entity.Bill;
import com.zzyl.vo.BillVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BillMapper extends BaseMapper<Bill> {

    Page<BillVo> pageQuery(Page<BillVo> pager, BillPageQueryDto dto);

    Page<BillVo> pageQueryArrearsBill(Page<BillVo> pager, BillPageQueryDto dto);
}

