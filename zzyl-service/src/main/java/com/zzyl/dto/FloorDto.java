package com.zzyl.dto;

import lombok.Data;

@Data
public class FloorDto {

    private Long id;//主键
    private String name; // 楼层名称
    private Integer code; // 楼层编号
    private String remark;//备注
}
