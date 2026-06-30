package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@SuperBuilder
@NoArgsConstructor
@TableName("sys_post")
public class Post {

    private Long id; // 主键
    private String deptNo;//部门编号
    private String postNo;//岗位编码：父部门编号+01【2位】
    private String postName;//岗位名称
    private Integer sortNo;//显示顺序
    private String dataState;//数据状态（0正常 1停用）

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
