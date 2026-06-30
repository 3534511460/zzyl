package com.zzyl.controller.manager;

import cn.hutool.core.lang.UUID;
import com.zzyl.base.ResponseResult;
import com.zzyl.utils.AliyunOssUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

@Slf4j
@RestController
@RequestMapping("/common")
@Api(tags = "通用接口")
public class CommonController {

    @ApiOperation("文件上传")
    @PostMapping("/upload")
    @SneakyThrows
    public ResponseResult<String> uploadFile(MultipartFile file) {
        InputStream inputStream = file.getInputStream();
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String fileName = UUID.fastUUID().toString(true) + extension;
        String url = AliyunOssUtil.uploadFile(inputStream, fileName);
        return ResponseResult.success(url);
    }

    @GetMapping("/get-detail-list")
    @ApiOperation("获取详情列表")
    public ResponseResult<Object> getDetailList() {
        return ResponseResult.success();
    }

    @PostMapping("/validate-password")
    @ApiOperation("验证密码")
    public ResponseResult<Void> validatePassword(@RequestBody Object params) {
        return ResponseResult.success();
    }

}
