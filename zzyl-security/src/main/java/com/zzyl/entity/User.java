package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@SuperBuilder
@NoArgsConstructor
@TableName("sys_user")
public class User {

    private Long id; // 主键
    private String avatar;//头像地址
    private String username;//用户账号
    private String password;//密码
    private String nickName;//用户昵称
    private String email;//用户邮箱
    private String realName;//真实姓名
    private String mobile;//手机号码
    private String sex;//用户性别（0男 1女 2未知）
    private String dataState;//数据状态（0正常 1停用）
    private String deptNo;//部门编号
    private String postNo;//岗位编号

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}
