package com.zzyl.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel(value = "RoomDto", description = "客房信息")
public class RoomDto {

    private Long id;//主键
    private String code; // 客房编号
    private Integer sort; // 客房排序
    private String typeName; // 客房类型名称
    private Long floorId; // 楼层id
    private String remark;//备注
}
