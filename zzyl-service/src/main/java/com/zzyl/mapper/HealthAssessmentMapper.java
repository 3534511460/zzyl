package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zzyl.entity.HealthAssessment;
import org.apache.ibatis.annotations.Mapper;

/**
 * 健康评估 Mapper 接口
 */
@Mapper
public interface HealthAssessmentMapper extends BaseMapper<HealthAssessment> {
}