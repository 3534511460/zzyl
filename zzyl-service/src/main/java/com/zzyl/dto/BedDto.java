package com.zzyl.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel("床位实体类")
public class BedDto {

    private Long id;//主键
    private String bedNumber; // 床位编号
    private Integer bedStatus; // 床位状态: 未入住0, 已入住1
    private Long roomId; // 房间ID
    private Integer sort; // 排序号
    private String remark;//备注
}
