package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("`order`")
public class Order {

    private Long id; // 主键
    private String orderNo; // 订单号
    private Long tradingOrderNo; // 订单号
    private Integer paymentStatus; // 支付状态
    private BigDecimal amount; // 订单金额
    private BigDecimal refund; // 退款金额
    private String isRefund; // 是否退款
    private Long memberId; // 下单会员ID
    private Long projectId; // 项目ID
    private Long elderId; // 老人ID
    private LocalDateTime estimatedArrivalTime; // 预计到达时间
    private String reason; // 原因
    private Integer status; // 订单状态

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注

}
