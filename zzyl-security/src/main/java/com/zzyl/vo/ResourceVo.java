package com.zzyl.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@ApiModel("资源菜单VO")
public class ResourceVo {

    private Long id; // 主键
    private String resourceNo; // 资源编号
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private String parentResourceNo; // 父资源编号
    private String resourceName; // 资源名称
    private String resourceType; // 资源类型：s平台 c目录 m菜单 r按钮
    private String requestPath; // 请求地址
    private String dataState; // 是否有效
    private String label; // 权限标识
    private Integer sortNo; // 排序
    private String icon; // 图标
    private String[] checkedIds; // 列表选择：选中职位Ids
    private String[] checkedResourceNos; // TREE结构：选中资源编号
    private String roleId; // 角色查询资源：资源对应角色id
    private Integer level = 4; // 层级

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
    private Long createBy; // 创建者
    private Long updateBy; // 更新者
    private String creator; // 创建人名称
    private String updater; // 更新人名称
    private String remark; // 备注
}
