package com.zzyl.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@ApiModel("部门DTO")
public class DeptDto {

    private Long id; // 主键
    private String parentDeptNo; // 父部门编号
    private String deptNo; // 部门编号
    private String deptName; // 部门名称
    private Integer sortNo; // 排序
    private Long leaderId; // 负责人Id
    private String dataState; // 是否启用（0:启用，1:禁用）
    private Integer level = 4; // 层级

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
