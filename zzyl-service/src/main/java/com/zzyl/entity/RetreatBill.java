package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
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
@ApiModel(description = "退住账单实体类")
@TableName("retreat_bill")
public class RetreatBill {

    private Long id; // 主键
    private String billJson; // 账单json数据
    private Long elderId; // 老人ID
    private Integer isRefund; // 是否退款
    private BigDecimal refundAmount; // 退款金额
    private String refundVoucherUrl; // 退款凭证URL
    private Long retreatId; // 退住id
    private String tradingChannel; // 支付渠道

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
