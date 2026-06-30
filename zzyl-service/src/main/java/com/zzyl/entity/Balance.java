package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;


/**
 * 余额实体类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("balance")
public class Balance {

    private Long id; // 主键
    private BigDecimal prepaidBalance; // 预付款余额
    private BigDecimal depositAmount; // 押金金额
    private BigDecimal arrearsAmount; // 欠费金额
    private LocalDateTime paymentDeadline; // 缴费截止日期
    private Integer status; // 状态（0：正常，1：退住）
    private Long elderId; // 老人id
    private String elderName; // 老人姓名
    private String bedNo; // 床位号

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
