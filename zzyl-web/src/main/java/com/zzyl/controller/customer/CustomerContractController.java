package com.zzyl.controller.customer;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.ContractPageQueryDto;
import com.zzyl.service.ContractService;
import com.zzyl.vo.ContractVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer/contract")
@Api(tags = "客户合同管理")
public class CustomerContractController {

    @Autowired
    private ContractService contractService;

    @GetMapping("/list")
    @ApiOperation("查询客户合同列表")
    public ResponseResult<PageBean<ContractVo>> list(ContractPageQueryDto dto) {
        return ResponseResult.success(contractService.pageQuery(dto));
    }
}
