package com.zzyl.dto;

import lombok.Data;

@Data
public class DeviceDto {
    private Long id;//主键
    private String iotId;
    private String nickname;
    private String productKey;

    private String productName; // 产品名称
    private String deviceDescription; // 位置名称回显字段
    private Integer locationType; // 位置类型 0 老人 1位置
    private String bindingLocation; // 绑定位置
    private String deviceName; // 设备名称
    private Integer physicalLocationType; // 物理位置类型 0楼层 1房间 2床位
    private String remark;//备注
}