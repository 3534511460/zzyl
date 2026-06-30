package com.zzyl.controller;

import com.zzyl.base.ResponseResult;
import com.zzyl.service.UserService;
import com.zzyl.vo.LoginVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Api(tags = "通用信息")
public class InfoController {

    @Autowired
    private UserService userService;

    @GetMapping("/getInfo")
    @ApiOperation("获取当前用户信息")
    public ResponseResult<LoginVo> getInfo() {
        LoginVo loginVo = userService.getLoginInfo();
        return ResponseResult.success(loginVo);
    }

    @PostMapping("/login")
    @ApiOperation("注册/登录")
    public ResponseResult<Void> register() {
        return ResponseResult.success();
    }
}
