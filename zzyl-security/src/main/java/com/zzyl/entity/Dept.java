package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@SuperBuilder
@NoArgsConstructor
@TableName("sys_dept")
public class Dept {

    private Long id; // 主键
    private String parentDeptNo;//父部门编号
    private String deptNo;//部门编号
    private String deptName;//部门名称
    private Integer sortNo;//排序
    private String dataState;//数据状态（0正常 1停用）
    private Long leaderId;//负责人Id

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}


