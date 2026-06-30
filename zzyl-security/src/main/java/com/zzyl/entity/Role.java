package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@SuperBuilder
@NoArgsConstructor
@TableName("sys_role")
public class Role {

    private Long id; // 主键
    private String dataScope;//数据范围：0自定义  1本人 2本部门及以下 3本部门 4全部
    private String dataState;//数据状态（0正常 1停用）
    private String label;//权限标识
    private String roleName;//角色名称
    private Integer sortNo;//排序

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
