package com.zzyl.vo;

import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@ApiModel(value = "NursingLevelVo对象", description = "护理等级VO类")
public class NursingLevelVo {

    private Long id;
    private String name; // 等级名称
    private String planName; // 护理计划名称
    private Long planId; // 护理计划ID
    private BigDecimal fee; // 护理费用
    private Integer status; // 状态（0：禁用，1：启用）
    private String description; // 等级说明
    private Long cid; // 配置ID

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
    private Long createBy; // 创建者
    private Long updateBy; // 更新者
    private String creator; // 创建人名称
    private String updater; // 更新人名称
    private String remark; // 备注
}
