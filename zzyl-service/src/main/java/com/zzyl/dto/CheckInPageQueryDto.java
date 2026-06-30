package com.zzyl.dto;

import lombok.Data;

@Data
public class CheckInPageQueryDto {

    private Integer status;
    private String elderName;
    private String idCardNo;
    private Integer pageNum;
    private Integer pageSize;

}
