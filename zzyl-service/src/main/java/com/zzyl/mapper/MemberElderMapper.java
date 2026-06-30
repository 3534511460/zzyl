package com.zzyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zzyl.dto.MemberElderPageQueryDto;
import com.zzyl.entity.MemberElder;
import com.zzyl.vo.MemberElderVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 客户老人关联 Mapper
 */
@Mapper
public interface MemberElderMapper extends BaseMapper<MemberElder> {

    Page<MemberElderVo> listByPage(Page<MemberElderVo> pager, MemberElderPageQueryDto dto);

    List<MemberElderVo> listByMemberId(Long memberId);
}

