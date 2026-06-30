package com.zzyl.controller.manager;

import com.zzyl.base.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/form")
@Api(tags = "表单管理")
public class FormController {

    @PostMapping("/step")
    @ApiOperation("提交表单步骤")
    public ResponseResult<Object> step(@RequestBody Object formData) {
        return ResponseResult.success(formData);
    }
}
