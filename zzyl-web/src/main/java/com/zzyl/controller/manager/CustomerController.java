package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.MemberPageQueryDto;
import com.zzyl.service.MemberService;
import com.zzyl.vo.MemberVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@Api(tags = "客户管理相关接口")
@RestController
@RequestMapping("/c-user")
public class CustomerController {

    @Resource
    private MemberService memberService;

    @ApiOperation(value = "分页查询客户信息")
    @GetMapping("/page")
    public ResponseResult<PageBean<MemberVo>> pageQuery(MemberPageQueryDto dto) {
        PageBean<MemberVo> pageBean = memberService.pageQuery(dto);
        return ResponseResult.success(pageBean);
    }
}
