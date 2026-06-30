package com.zzyl.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@ApiModel("修改密码DTO")
public class PasswordDto {

    private Long id; // 主键
    private String pw; // 新密码
    private String oldPw; // 旧密码
}