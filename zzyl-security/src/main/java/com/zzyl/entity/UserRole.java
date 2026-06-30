package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@SuperBuilder
@NoArgsConstructor
@TableName("sys_user_role")
public class UserRole {

    private Long id; // 主键
    private Long userId;//用户ID
    private Long roleId;//角色ID
    private String dataState;//数据状态（0正常 1停用）

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
