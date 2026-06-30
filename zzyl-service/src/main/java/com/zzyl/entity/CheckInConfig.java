package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 入住配置实体类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("check_in_config")
public class CheckInConfig {

    private Long id; // 主键id
    private Long elderId; // 老人id
    private String checkInCode; // 入住编码
    private LocalDateTime checkInStartTime; // 入住开始时间
    private LocalDateTime checkInEndTime; // 入住结束时间
    private Long nursingLevelId; // 护理等级id
    private String nursingLevelName; // 护理等级名称
    private String bedNumber; // 床位号
    private LocalDateTime costStartTime; // 费用开始时间
    private LocalDateTime costEndTime; // 费用结束时间
    private BigDecimal depositAmount; // 押金金额
    private BigDecimal nursingCost; // 护理费用
    private BigDecimal bedCost; // 床位费用
    private BigDecimal otherCost; // 其他费用
    private BigDecimal medicalInsurancePayment; // 医保支付金额
    private BigDecimal governmentSubsidy; // 政府补贴金额

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
