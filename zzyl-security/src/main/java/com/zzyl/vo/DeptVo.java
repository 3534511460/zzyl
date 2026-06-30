package com.zzyl.vo;

import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@ApiModel("部门VO")
public class DeptVo {

    private Long id; // 主键
    private String parentDeptNo; // 父部门编号
    private String deptNo; // 部门编号
    private String deptName; // 部门名称
    private Integer sortNo; // 排序
    private String dataState; // 是否有效
    private Long leaderId; // 负责人Id
    private String leaderName; // 负责人姓名
    private String roleId; // 角色查询部门：部门对应角色id
    private Integer level = 4; // 层级
    private Integer childCount; // 子部门的数量
    protected String createDay; // 创建时间

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
    private Long createBy; // 创建者
    private Long updateBy; // 更新者
    private String creator; // 创建人名称
    private String updater; // 更新人名称
    private String remark; // 备注
}
