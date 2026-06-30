package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zzyl.dto.RetreatPageQueryDto;
import com.zzyl.entity.Retreat;
import com.zzyl.vo.RetreatPageQueryVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RetreatMapper extends BaseMapper<Retreat> {

    Page<RetreatPageQueryVo> pageQuery(Page<RetreatPageQueryVo> pager, RetreatPageQueryDto dto);
}
