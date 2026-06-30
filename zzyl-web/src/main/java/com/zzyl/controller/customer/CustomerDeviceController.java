package com.zzyl.controller.customer;

import com.zzyl.base.ResponseResult;
import com.zzyl.service.DeviceService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@Api(tags = "客户家属端数据报表")
@RestController
@RequestMapping("/customer/user")
public class CustomerDeviceController {

    @Autowired
    private DeviceService deviceService;

    @GetMapping("/devices")
    public ResponseResult<?> getDevices() {
        return ResponseResult.success(deviceService.getAllProducts());
    }
}
