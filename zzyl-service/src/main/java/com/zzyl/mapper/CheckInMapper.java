package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zzyl.dto.CheckInPageQueryDto;
import com.zzyl.entity.CheckIn;
import com.zzyl.vo.CheckInPageQueryVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CheckInMapper extends BaseMapper<CheckIn> {


    Page<CheckInPageQueryVo> pageQuery(Page<CheckInPageQueryVo> pager, CheckInPageQueryDto dto);
}