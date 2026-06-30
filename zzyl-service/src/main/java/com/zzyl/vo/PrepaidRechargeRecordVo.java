package com.zzyl.vo;

import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@ApiModel(description = "预付费充值记录")
public class PrepaidRechargeRecordVo {

    private Long id;
    private BigDecimal rechargeAmount; // 充值金额
    private String rechargeVoucher; // 充值凭证
    private String rechargeMethod; // 充值方式
    private Long elderId; // 老人ID
    private String elderName; // 老人姓名
    private String idCardNo; // 身份证号
    private String prepaidRechargeNo; // 编号

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
    private Long createBy; // 创建者
    private Long updateBy; // 更新者
    private String creator; // 创建人名称
    private String updater; // 更新人名称
    private String remark; // 备注
}
