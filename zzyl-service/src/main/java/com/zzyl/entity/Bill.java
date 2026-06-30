package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zzyl.vo.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


/**
 * 账单实体类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("bill")
public class Bill {

    private Long id; // 账单id
    private String billNo; // 账单编号
    private String checkInCode; // 入住编码
    private Integer billType; // 账单类型
    private String billMonth; // 账单月份
    private Long elderId; // 老人id
    private BigDecimal billAmount; // 账单金额
    private BigDecimal payableAmount; // 应付金额
    private LocalDateTime paymentDeadline; // 缴费截止日期
    private Integer transactionStatus; // 交易状态
    private LocalDateTime billStartTime; // 账单开始时间
    private LocalDateTime billEndTime; // 账单结束时间
    private Integer totalDays; // 账单总天数
    private BigDecimal currentCost; // 本期应付
    private BigDecimal depositAmount; // 押金金额
    private BigDecimal prepaidAmount; // 预付款支付金额
    private Long tradingOrderNo;
    private String lname; // 等级名称
    private String typeName; // 房间类型名称
    @TableField(exist = false)
    private ElderVo elderVo;
    @TableField(exist = false)
    private BigDecimal total; // 总欠费金额
    @TableField(exist = false)
    private List<TradingVo> tradingVo;
    @TableField(exist = false)
    private RefundRecordVo refundRecordVo;
    @TableField(exist = false)
    private CheckInConfigVo checkInConfigVo;
    @TableField(exist = false)
    private BedVo bedVo;

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
