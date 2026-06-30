package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.ElderPageQueryDto;
import com.zzyl.dto.NursingElderDto;
import com.zzyl.entity.Elder;
import com.zzyl.entity.NursingElder;
import com.zzyl.mapper.ElderMapper;
import com.zzyl.vo.ElderCheckInInfoVo;
import com.zzyl.vo.ElderPageQueryVo;
import com.zzyl.vo.ElderVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ElderService extends ServiceImpl<ElderMapper, Elder> {

    @Resource
    private NursingElderService nursingElderService;

    /**
     * 老人信息分页查询
     */
    public PageBean<ElderPageQueryVo> pageQuery(ElderPageQueryDto dto) {
        Page<Elder> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        this.lambdaQuery()
                .like(StrUtil.isNotBlank(dto.getName()), Elder::getName, dto.getName())
                .like(StrUtil.isNotBlank(dto.getIdCardNo()), Elder::getIdCardNo, dto.getIdCardNo())
                .eq(Elder::getStatus, 0)
                .page(pager);
        return PageBean.of(pager, ElderPageQueryVo.class);
    }

    public List<ElderVo> selectList() {
        List<Elder> elder = this.lambdaQuery().eq(Elder::getStatus, 0).list();
        return BeanUtil.copyToList(elder, ElderVo.class);
    }

    public void setNursing(List<NursingElderDto> nursingElders) {
        List<NursingElder> nursingElderList = new ArrayList<>();
        nursingElders.forEach(v -> {
            v.getNursingIds().forEach(v1 -> {
                NursingElder nursingElder = BeanUtil.toBean(v, NursingElder.class);
                nursingElder.setNursingId(v1);
                nursingElderList.add(nursingElder);
            });
        });

        List<Long> elderIds = CollUtil.getFieldValues(nursingElders, "elderId", Long.class);
        nursingElderService.lambdaUpdate()
                .in(NursingElder::getElderId, elderIds)
                .remove();
        nursingElderService.saveBatch(nursingElderList);
    }

    public ElderVo selectByIdCard(String idCardNo) {
        Elder elder = lambdaQuery().eq(Elder::getIdCardNo, idCardNo).one();
        if (elder == null) {
            return null;
        }
        return BeanUtil.toBean(elder, ElderVo.class);
    }

    public ElderCheckInInfoVo getCheckInInfo(Long id) {
        Elder elder = this.getById(id);
        return BeanUtil.toBean(elder, ElderCheckInInfoVo.class);
    }
}

