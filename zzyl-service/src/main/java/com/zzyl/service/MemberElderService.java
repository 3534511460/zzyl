package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.MemberElderDto;
import com.zzyl.dto.MemberElderPageQueryDto;
import com.zzyl.entity.Elder;
import com.zzyl.entity.MemberElder;
import com.zzyl.mapper.MemberElderMapper;
import com.zzyl.utils.JwtUtil;
import com.zzyl.vo.MemberElderVo;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MemberElderService extends ServiceImpl<MemberElderMapper, MemberElder> {

    public PageBean<MemberElderVo> listByPage(MemberElderPageQueryDto dto) {
        Page<MemberElderVo> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        //获取会员id
        //从请求头中获取令牌（会员id）
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String token = request.getHeader("Authorization");
        Claims map = JwtUtil.parseJWT(token);
        Long memberId = map.get("id", Long.class);
        dto.setMemberId(memberId);

        this.baseMapper.listByPage(pager, dto);
        return PageBean.of(pager, MemberElderVo.class);
    }

    public List<MemberElderVo> myElderList() {
        //获取会员id
        //从请求头中获取令牌（会员id）
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String token = request.getHeader("Authorization");
        Claims map = JwtUtil.parseJWT(token);
        Long memberId = map.get("id", Long.class);

        List<MemberElderVo> memberElders = this.baseMapper.listByMemberId(memberId);
        return BeanUtil.copyToList(memberElders, MemberElderVo.class);
    }


    @Autowired
    private ElderService elderService;

    /**
     * 添加会员老人关系
     */
    public void addMemberElder(MemberElderDto dto) {
        //dto：老人身份证、老人姓名、老人称呼
        //目的：向关联表中添加一条数据（会员ID、老人ID、称呼）

        //1. 根据老人身份证、姓名查询
        Elder elder = elderService.lambdaQuery()
                .eq(Elder::getIdCardNo, dto.getIdCard())
                .eq(Elder::getName, dto.getName())
                .one();
        if (elder == null) {
            throw new RuntimeException("老人信息有误！");
        }

        //2. 从请求头中获取令牌（会员id）
        //获取会员id
        //从请求头中获取令牌（会员id）
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String token = request.getHeader("Authorization");
        Claims map = JwtUtil.parseJWT(token);
        Long memberId = map.get("id", Long.class);

        //3. 添加会员老人的关系
        MemberElder memberElder = BeanUtil.toBean(dto, MemberElder.class);
        memberElder.setMemberId(memberId);
        memberElder.setElderId(elder.getId());
        memberElder.setCreateTime(LocalDateTime.now());
        memberElder.setUpdateTime(LocalDateTime.now());
        memberElder.setCreateBy(memberId);
        memberElder.setUpdateBy(memberId);

        this.save(memberElder);
    }

}

