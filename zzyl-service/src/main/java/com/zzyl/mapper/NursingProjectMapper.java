package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zzyl.dto.NursingProjectPageQueryDto;
import com.zzyl.entity.NursingProject;
import com.zzyl.vo.NursingProjectVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface NursingProjectMapper extends BaseMapper<NursingProject> {

    /**
     * 分页查询
     */
    Page<NursingProjectVo> pageQuery(Page<NursingProjectVo> pager, NursingProjectPageQueryDto dto);
}