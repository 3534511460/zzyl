package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("nursing_project_plan")
public class NursingProjectPlan {

    private Long id; // 主键
    private Long planId; // 计划id
    private Long projectId; // 项目id
    private String executeTime; // 计划执行时间
    private Integer executeCycle; // 执行周期
    private Integer executeFrequency; // 执行频次

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
