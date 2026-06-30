package com.zzyl.dto;

import lombok.Data;

@Data
public class MemberPageQueryDto {
    private Integer pageNum;
    private Integer pageSize;
    private String phone;
    private String nickname;

}
