package com.zzyl.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户表
 */
@Data
@NoArgsConstructor
public class LoginVo {

    private Long id; // 主键
    private String username; // 用户账号
    private String password; // 密码
    private String remark; // 备注
    private String userType; // 用户类型（0:系统用户,1:客户）
    private String nickName; // 用户昵称
	private String avatar; // 头像
    private String email; // 用户邮箱
    private String realName; // 真实姓名
    private String mobile; // 手机号码
    private String sex; // 用户性别（0男 1女 2未知）

    private String deptNo; // 部门编号
    private String postNo; // 职位编号

    private String userToken; // 用户令牌
}
