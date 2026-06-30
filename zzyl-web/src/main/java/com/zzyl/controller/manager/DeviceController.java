package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.DeviceDto;
import com.zzyl.dto.DevicePageQueryDto;
import com.zzyl.entity.Device;
import com.zzyl.service.DeviceService;
import com.zzyl.vo.DeviceVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@Api(tags = "Iot设备管理")
@RequestMapping("/iot")
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    @GetMapping("/allProduct")
    @ApiOperation("查询所有产品")
    public ResponseResult<List<Device>> getAllProducts() {
        return ResponseResult.success(deviceService.getAllProducts());
    }

    @GetMapping("/pageQueryDevice")
    @ApiOperation("分页查询设备")
    public ResponseResult<PageBean<DeviceVo>> pageQuery(DevicePageQueryDto dto) {
        return ResponseResult.success(deviceService.pageQuery(dto));
    }

    @PostMapping("/RegisterDevice")
    @ApiOperation("注册设备")
    public ResponseResult<Void> registerDevice(@RequestBody DeviceDto dto) {
        deviceService.registerDevice(dto);
        return ResponseResult.success();
    }

    @PostMapping("/UpdateDevice")
    @ApiOperation("更新设备")
    public ResponseResult<Void> updateDevice(@RequestBody DeviceDto dto) {
        deviceService.updateDevice(dto);
        return ResponseResult.success();
    }

    @DeleteMapping("/DeleteDevice")
    @ApiOperation("删除设备")
    public ResponseResult<Void> deleteDevice(Long id) {
        deviceService.deleteDevice(id);
        return ResponseResult.success();
    }

    @PostMapping("/QueryDeviceDetail")
    @ApiOperation("查询设备详情")
    public ResponseResult<DeviceVo> queryDeviceDetail(@RequestBody Map<String, Object> params) {
        Object idObj = params.get("id");
        Long id = idObj != null ? Long.valueOf(idObj.toString()) : null;
        if (id != null) {
            return ResponseResult.success(deviceService.getDetail(id));
        }
        return ResponseResult.success(null);
    }

    @PostMapping("/QueryThingModelPublished")
    @ApiOperation("查询物模型")
    public ResponseResult<Map<String, Object>> queryThingModel(@RequestBody Map<String, Object> params) {
        return ResponseResult.success(Collections.emptyMap());
    }

    @PostMapping("/QueryDevicePropertyStatus")
    @ApiOperation("查询设备属性状态")
    public ResponseResult<Map<String, Object>> queryDevicePropertyStatus(@RequestBody Map<String, Object> params) {
        return ResponseResult.success(Collections.emptyMap());
    }

    @PostMapping("/QueryDevicePropertyData")
    @ApiOperation("查询设备属性数据")
    public ResponseResult<List<Map<String, Object>>> queryDevicePropertyData(@RequestBody Map<String, Object> params) {
        return ResponseResult.success(Collections.emptyList());
    }

    @GetMapping("/pageQueryDeviceServiceData")
    @ApiOperation("分页查询设备服务数据")
    public ResponseResult<PageBean<Map<String, Object>>> pageQueryDeviceServiceData(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageBean<Map<String, Object>> page = PageBean.of();
        return ResponseResult.success(page);
    }

    @PostMapping("/deviceOpenDoor/{id}")
    @ApiOperation("设备开门")
    public ResponseResult<Void> deviceOpenDoor(@PathVariable Long id) {
        deviceService.openDoor(id);
        return ResponseResult.success();
    }

    @PostMapping("/syncProductList")
    @ApiOperation("同步产品列表")
    public ResponseResult<Void> syncProductList() {
        deviceService.syncProductList();
        return ResponseResult.success();
    }
}
