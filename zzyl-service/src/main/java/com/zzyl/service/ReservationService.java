package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.ReservationDto;
import com.zzyl.dto.ReservationQueryDto;
import com.zzyl.entity.Reservation;
import com.zzyl.mapper.ReservationMapper;
import com.zzyl.utils.JwtUtil;
import com.zzyl.vo.ReservationVo;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Service
public class ReservationService extends ServiceImpl<ReservationMapper, Reservation> {

    public PageBean<ReservationVo> pageQuery4Admin(ReservationQueryDto dto) {
        Page<ReservationVo> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        this.baseMapper.pageQuery(pager, dto);
        return PageBean.of(pager, ReservationVo.class);
    }

    public void addReservation(ReservationDto dto) {
        Reservation reservation = BeanUtil.toBean(dto, Reservation.class);
        reservation.setStatus(0); //0待报道
        //补全创建人 会员id
        //从请求头中获取令牌（会员id）
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String token = request.getHeader("Authorization");
        Claims map = JwtUtil.parseJWT(token);
        Long memberId = map.get("id", Long.class);
        reservation.setCreateBy(memberId);

        this.save(reservation);
    }

    public PageBean<ReservationVo> pageQueryCustomerReservation(Integer pageNum, Integer pageSize, Integer status) {
        //从请求头中获取令牌（会员id）
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String token = request.getHeader("Authorization");
        Claims map = JwtUtil.parseJWT(token);
        Long memberId = map.get("id", Long.class);

        //3.调用mapper分页查询
        ReservationQueryDto dto = new ReservationQueryDto();
        dto.setUserId(memberId);
        dto.setStatus(status);

        Page<ReservationVo> pager = new Page<>(pageNum, pageSize);
        this.baseMapper.pageQuery(pager, dto);

        return PageBean.of(pager, ReservationVo.class);
    }

    public void cancelReservation(Long id) {
        this.lambdaUpdate()
                .eq(Reservation::getId, id)
                .set(Reservation::getStatus, 2)
                .update();
    }

    public void handleArrive(Long id) {
        this.lambdaUpdate()
                .eq(Reservation::getId, id)
                .set(Reservation::getStatus, 1)
                .update();
    }
}
