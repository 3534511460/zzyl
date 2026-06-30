package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;


/**
 * 资金流水实体类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("fund_flow")
public class FundFlow {

    private Long id; // 主键id
    private Integer balanceType; // 余额类型
    private Integer fundDirection; // 资金流向
    private String relatedBillNo; // 相关单据号
    private String flowReason; // 流水原因
    private BigDecimal amount; // 金额
    private Long elderId; // 老人id
    private String elderName; // 老人姓名
    private String bedNo; // 床位号

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}

