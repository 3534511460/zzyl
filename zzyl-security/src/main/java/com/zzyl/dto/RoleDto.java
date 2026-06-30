package com.zzyl.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@SuperBuilder
@NoArgsConstructor
@ApiModel("角色DTO")
public class RoleDto {

    private Long id; // 主键
    private String roleName; // 角色名称
    private String label; // 角色标识
    private Integer sortNo; // 排序
    private String userId; // 人员查询部门：当前人员Id
    private String dataScope; // 数据范围（0自定义  1本人 2本部门及以下 3本部门 4全部）
    private String dataState; // 是否启用（0:启用，1:禁用）
    private String[] checkedResourceNos; // TREE结构：选中资源No
    private String[] checkedDeptNos; // TREE结构：选中部门No

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
