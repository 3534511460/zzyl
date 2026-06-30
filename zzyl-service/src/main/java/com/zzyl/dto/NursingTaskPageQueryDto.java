package com.zzyl.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel("护理项目分页查询请求参数对象")
public class NursingTaskPageQueryDto {
    private Integer pageNum;
    private Integer pageSize;
    private String elderName;
    private Integer status;
    private Long nurseId;
    private Long projectId;
    private Long startTime;
    private Long endTime;
}
