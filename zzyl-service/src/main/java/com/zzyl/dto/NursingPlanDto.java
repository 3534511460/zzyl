package com.zzyl.dto;

import lombok.Data;

import java.util.List;

@Data
public class NursingPlanDto {

    private Long id;//主键
    private Integer sortNo; // 排序号
    private String planName; // 计划名称
    private Integer status; // 状态（0：禁用，1：启用）
    private List<NursingProjectPlanDto> projectPlans;
    private String remark;//备注
}
