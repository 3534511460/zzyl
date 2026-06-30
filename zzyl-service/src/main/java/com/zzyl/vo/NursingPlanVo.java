package com.zzyl.vo;

import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@ApiModel(description = "护理计划")
public class NursingPlanVo {

    private Long id;
    private Integer sortNo; // 护理计划排序号
    private String planName; // 护理计划名称
    private Integer status; // 状态（0：禁用，1：启用）
    private Long lid; // 护理等级id
    private Integer count; // 护理等级绑定数量

    private List<NursingProjectPlanVo> projectPlans; // 护理计划项目计划列表

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
    private Long createBy; // 创建者
    private Long updateBy; // 更新者
    private String creator; // 创建人名称
    private String updater; // 更新人名称
    private String remark; // 备注
}
