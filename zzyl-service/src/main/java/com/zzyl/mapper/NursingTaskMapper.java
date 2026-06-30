package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zzyl.dto.NursingTaskPageQueryDto;
import com.zzyl.entity.NursingTask;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface NursingTaskMapper extends BaseMapper<NursingTask> {

    Page<NursingTask> pageQuery(Page<NursingTask> pager, NursingTaskPageQueryDto dto);
}