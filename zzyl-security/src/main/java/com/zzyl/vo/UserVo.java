package com.zzyl.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * 用户表
 */
@Data
@NoArgsConstructor
public class UserVo {

    private Long id; // 主键
    private String username; // 用户账号
    private String password; // 密码
    private String userType; // 用户类型（0:系统用户,1:客户）
    private String nickName; // 用户昵称
    private String avatar; // 头像

    private String postNo; // 职位编号
    private String deptNo; // 部门编号
    private String postName; // 职位名称
    private String deptName; // 部门名称

    private String email; // 用户邮箱
    private String realName; // 真实姓名
    private String mobile; // 手机号码
    private String sex; // 用户性别（0男 1女 2未知）
    private String dataState;//数据状态（0正常 1停用）

    private Set<String> roleVoIds; // 查询用户：用户角色Ids
    private Set<String> roleLabels; // 构建令牌：用户角色标识
    private Set<String> roleNames;


    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
    private Long createBy; // 创建者
    private Long updateBy; // 更新者
    private String creator; // 创建人名称
    private String updater; // 更新人名称
    private String remark; // 备注
}
