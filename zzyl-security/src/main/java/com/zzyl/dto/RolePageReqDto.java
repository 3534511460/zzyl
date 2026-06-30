package com.zzyl.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
@ApiModel("角色分页查询DTO")
public class RolePageReqDto {

    private Integer pageNum; // 页码
    private Integer pageSize; // 页面大小

    private String roleName; // 角色名称
    private String dataState; // 是否启用（0:启用，1:禁用）
}
