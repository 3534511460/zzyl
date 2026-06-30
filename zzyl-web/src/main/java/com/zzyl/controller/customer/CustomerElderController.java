package com.zzyl.controller.customer;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.MemberElderDto;
import com.zzyl.dto.MemberElderPageQueryDto;
import com.zzyl.service.MemberElderService;
import com.zzyl.vo.MemberElderVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer/memberElder")
@Api(tags = "客户老人关联管理")
public class CustomerElderController {

    @Autowired
    private MemberElderService memberElderService;


    @ApiOperation(value = "添加客户老人关联关系")
    @PostMapping("/add")
    public ResponseResult<Void> addMemberElder(@RequestBody MemberElderDto dto) {
        memberElderService.addMemberElder(dto);
        return ResponseResult.success();
    }


    @ApiOperation(value = "删除客户老人关联关系")
    @DeleteMapping("/deleteById")
    public ResponseResult<Void> deleteMemberElder(Long id) {
        memberElderService.removeById(id);
        return ResponseResult.success();
    }


    @GetMapping("/list-by-page")
    @ApiOperation(value = "会员家人列表展示")
    public ResponseResult<PageBean<MemberElderVo>> listByPage(MemberElderPageQueryDto dto) {
        PageBean<MemberElderVo> pageInfo = memberElderService.listByPage(dto);
        return ResponseResult.success(pageInfo);
    }

    @GetMapping("/my")
    @ApiOperation(value = "我的家人列表")
    public ResponseResult<List<MemberElderVo>> myElderList() {
        List<MemberElderVo> memberElders = memberElderService.myElderList();
        return ResponseResult.success(memberElders);
    }

}


