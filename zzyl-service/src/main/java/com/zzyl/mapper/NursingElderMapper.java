package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zzyl.entity.NursingElder;
import com.zzyl.vo.UserVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface NursingElderMapper extends BaseMapper<NursingElder> {

    List<UserVo> selectUserByElderId(Long elderId);

    List<String> selectNameByElderId(Long elderId);
}