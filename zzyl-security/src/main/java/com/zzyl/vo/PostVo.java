package com.zzyl.vo;

import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@ApiModel("岗位VO")
public class PostVo {

    private Long id; // 主键
    private String deptNo; // 部门编号
    private String postNo; // 岗位编码：父部门编号+001【3位】
    private String postName; // 岗位名称
    private Integer sortNo; // 显示顺序
    private String[] checkedIds; // 列表选择：选中职位Ids
    private DeptVo deptVo; // 职位对应部门
    private String createDay;
    private String dataState;

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
    private Long createBy; // 创建者
    private Long updateBy; // 更新者
    private String creator; // 创建人名称
    private String updater; // 更新人名称
    private String remark; // 备注
}
