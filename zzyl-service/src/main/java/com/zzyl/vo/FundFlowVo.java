package com.zzyl.vo;

import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@ApiModel(description = "资金流水信息")
public class FundFlowVo {

    private Long id;
    private Integer balanceType; // 余额类型
    private Integer fundDirection; // 资金流向
    private String relatedBillNo; // 关联单据号
    private String flowReason; // 资金流水原因
    private BigDecimal amount; // 金额
    private Long elderId; // 老人ID
    private String elderName; // 老人姓名
    private String bedNo; // 床位号

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
    private Long createBy; // 创建者
    private Long updateBy; // 更新者
    private String creator; // 创建人名称
    private String updater; // 更新人名称
    private String remark; // 备注
}
