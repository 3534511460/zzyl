package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.collect.Lists;
import com.zzyl.base.PageBean;
import com.zzyl.dto.BillPageQueryDto;
import com.zzyl.entity.*;
import com.zzyl.enums.BillType;
import com.zzyl.mapper.BillMapper;
import com.zzyl.utils.JwtUtil;
import com.zzyl.vo.BillVo;
import com.zzyl.vo.CheckInConfigVo;
import com.zzyl.vo.RefundRecordVo;
import com.zzyl.vo.TradingVo;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BillService extends ServiceImpl<BillMapper, Bill> {

    @Autowired
    MemberElderService memberElderService;
    @Autowired
    MemberService memberService;
    @Autowired
    OrderService orderService;
    @Autowired
    TradingService tradingService;
    @Autowired
    RefundRecordService refundRecordService;

    public PageBean<BillVo> pageBillForAdmin(BillPageQueryDto dto) {
        Page<BillVo> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        this.baseMapper.pageQuery(pager, dto);
        return PageBean.of(pager, BillVo.class);
    }

    public PageBean<BillVo> pageQueryArrearsBill(BillPageQueryDto dto) {
        Page<BillVo> pager = new Page<>(dto.getPageNum(), dto.getPageSize());
        this.baseMapper.pageQueryArrearsBill(pager, dto);
        return PageBean.of(pager, BillVo.class);
    }

    public PageBean<BillVo> pageQuery4Customer(BillPageQueryDto dto) {
        //如果elderId有值，就只查询该老人的账单
        //如果elderId没有值，就查询该用户关联的所有老人账单
        if (ObjectUtil.isNotEmpty(dto.getElderId())) {
            List<Long> elderId = List.of(dto.getElderId());
            //给老人Id的集合赋值，因为它是sql中的动态条件
            dto.setElderIds(elderId);
        } else {
            //获取当前用户id
            ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            HttpServletRequest request = requestAttributes.getRequest();
            String token = request.getHeader("Authorization");
            Claims map = JwtUtil.parseJWT(token);
            Long memberId = map.get("id", Long.class);

            //根据用户id查询关联的老人列表
            List<MemberElder> memberElders = memberElderService.lambdaQuery()
                    .eq(MemberElder::getMemberId, memberId)
                    .list();
            //提取集合中每一个对象的某一个属性值
            List<Long> elderIds = CollUtil.getFieldValues(memberElders, "elderId", Long.class);
            dto.setElderIds(elderIds);
        }

        //开启分页查询
        Page<BillVo> pager = new Page<>(dto.getPageNum(), dto.getPageSize());

        this.baseMapper.pageQuery(pager, dto);
        return PageBean.of(pager, BillVo.class);
    }

    public BillVo getBillById(Long id) {
        Bill bill = this.getById(id);
        BillVo billVo = BeanUtil.toBean(bill, BillVo.class);
        CheckInConfigVo checkInConfigVo = billVo.getCheckInConfigVo();
        if (checkInConfigVo != null) {
            BigDecimal add = checkInConfigVo.getBedCost().add(checkInConfigVo.getNursingCost()).add(checkInConfigVo.getOtherCost());
            checkInConfigVo.setAdd1(add);
            BigDecimal add1 = checkInConfigVo.getGovernmentSubsidy().add(checkInConfigVo.getMedicalInsurancePayment());
            checkInConfigVo.setAdd2(add1);
            checkInConfigVo.setMonthCost(add.subtract(add1));
            billVo.setCheckInConfigVo(checkInConfigVo);
        }
        BigDecimal subtract = billVo.getBillAmount() != null && billVo.getPrepaidAmount() != null
                ? billVo.getBillAmount().subtract(billVo.getPrepaidAmount())
                : BigDecimal.ZERO;

        // 已支付 已关闭并且应付大于0的情况 展示其他支付方式的金额
        if (billVo.getTransactionStatus() != null && (billVo.getTransactionStatus().equals(1)
                || (billVo.getTransactionStatus().equals(2) && billVo.getPayableAmount() != null
                && billVo.getPayableAmount().compareTo(BigDecimal.ZERO) == 0))) {
            billVo.setOtherAmount(subtract);
        }

        if (billVo.getBillType() != null && billVo.getBillType().equals(BillType.PROJECT.getOrdinal())) {
            Trading tradByTradingOrderNo = tradingService.lambdaQuery().eq(Trading::getTradingOrderNo, bill.getTradingOrderNo()).one();
            if (ObjectUtil.isNotEmpty(tradByTradingOrderNo)) {
                RefundRecordVo refundRecordVo = new RefundRecordVo();
                List<RefundRecord> listByTradingOrderNo = refundRecordService.lambdaQuery().eq(RefundRecord::getTradingOrderNo, bill.getTradingOrderNo()).list();
                if (CollUtil.isNotEmpty(listByTradingOrderNo)) {
                    refundRecordVo = BeanUtil.toBean(listByTradingOrderNo.get(0), RefundRecordVo.class);

                }
                Member byId = memberService.getById(tradByTradingOrderNo.getCreateBy());
                if (ObjectUtil.isNotEmpty(byId)) {
                    tradByTradingOrderNo.setMemberCreator(byId.getName());
                    tradByTradingOrderNo.setPhone(byId.getPhone());
                    billVo.setMemberCreator(byId.getName());
                    refundRecordVo.setCreator(byId.getName());
                }
                billVo.setRefundRecordVo(refundRecordVo);
                List<Order> orders = orderService.lambdaQuery().eq(Order::getTradingOrderNo, bill.getTradingOrderNo()).list();
                if (CollUtil.isNotEmpty(orders)) {
                    billVo.setOrderId(orders.get(0).getId());
                    billVo.setOrderNo(orders.get(0).getOrderNo());
                    String format = LocalDateTimeUtil.format(orders.get(0).getCreateTime(), "yyyy-MM");
                    billVo.setBillMonth(format);
                }
                billVo.setTradingVo(Lists.newArrayList(BeanUtil.toBean(tradByTradingOrderNo, TradingVo.class)));
            }
        }
        return billVo;
    }

    public void payRecord(BillVo billVo) {
        Bill bill = new Bill();
        bill.setId(billVo.getId());
        bill.setTransactionStatus(1);
        this.updateById(bill);
    }
}