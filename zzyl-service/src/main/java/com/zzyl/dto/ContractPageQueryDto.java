package com.zzyl.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel("合同信息")
public class ContractPageQueryDto {

    private Integer pageNum;
    private Integer pageSize;
    private String contractNo;
    private String phone;
    private String elderName;
    private Integer status;
    private Long startTime;
    private Long endTime;
}


