package com.zzyl.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("device_data")
public class DeviceData {

    private Long id; // 主键
    private String accessLocation;//接入位置
    private Integer locationType;//位置类型 0：随身设备 1：固定设备
    private Integer physicalLocationType;//物理位置类型 0楼层 1房间 2床位
    private String deviceDescription;//位置备注
    private LocalDateTime alarmTime;//报警时间
    private String functionId;//功能标识符
    private String dataValue;//数据值
    private String iotId;//物联网设备ID
    private String nickname;//备注名称
    private String deviceName;//设备名称
    private String productKey;//所属产品的key
    private String productName;//产品名称

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private Long createBy; // 创建人
    private Long updateBy; // 更新人
    private String remark; // 备注
}