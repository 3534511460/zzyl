package com.zzyl.dto;

import lombok.Data;

@Data
public class ElderPageQueryDto {

    private String name;
    private String idCardNo;
    private String status;
    private Integer pageNum;
    private Integer pageSize;
}
