package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zzyl.dto.NursingPlanPageQueryDto;
import com.zzyl.entity.NursingPlan;
import com.zzyl.vo.NursingPlanVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface NursingPlanMapper extends BaseMapper<NursingPlan> {

    /**
     * 护理计划分页查询
     */
    Page<NursingPlanVo> pageQuery(Page<NursingPlanVo> pager, NursingPlanPageQueryDto dto);

    /**
     * 根据id查询护理计划详情
     */
    NursingPlanVo getNursingPlanById(Long id);
}
