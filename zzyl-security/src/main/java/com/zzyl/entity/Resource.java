package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@SuperBuilder
@NoArgsConstructor
@TableName("sys_resource")
public class Resource {

    private Long id; // 主键
    private String dataState;//数据状态（0正常 1停用）
    private String icon;//图标
    private String label;//权限标识
    private String parentResourceNo;//父资源编号
    private String requestPath;//请求地址
    private String resourceName;//资源名称
    private String resourceNo;//资源编号
    private String resourceType;//资源类型：s平台 c目录 m菜单 r按钮
    private Integer sortNo;//排序

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
