package com.zzyl.dto;

import lombok.Data;

@Data
public class VisitPageQueryDto {

    private int pageNum;
    private int pageSize;
    private String name;
    private String phone;
    private Integer status;
    private Integer type;
    private Long startTime;
    private Long endTime;
}
