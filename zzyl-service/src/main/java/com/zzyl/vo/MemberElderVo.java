package com.zzyl.vo;

import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@ApiModel("客户老人关联实体类")
public class MemberElderVo {

    private Long id;
    private Long memberId; // 客户id
    private Long elderId; // 老人id
    private ElderVo elderVo; // 老人信息
    private BedVo bedVo; // 床位信息
    private RoomVo roomVo; // 房间信息
    private List<DeviceVo> deviceVos; // 老人关联的设备列表

    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 修改时间
    private Long createBy; // 创建者
    private Long updateBy; // 更新者
    private String creator; // 创建人名称
    private String updater; // 更新人名称
    private String remark; // 备注
}


