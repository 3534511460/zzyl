package com.zzyl.controller.manager;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.service.MessageService;
import com.zzyl.vo.MessageVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/message")
@Api(tags = "消息管理")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @GetMapping("/pageQuery")
    @ApiOperation("分页查询消息")
    public ResponseResult<PageBean<MessageVo>> pageQuery(Integer pageNum, Integer pageSize) {
        return ResponseResult.success(messageService.pageQuery(pageNum, pageSize));
    }

    @DeleteMapping("/batchDelete")
    @ApiOperation("批量删除消息")
    public ResponseResult<Void> batchDelete(String ids) {
        List<Long> idList = Arrays.stream(ids.split(",")).map(Long::parseLong).toList();
        messageService.batchDelete(idList);
        return ResponseResult.success();
    }

    @DeleteMapping("/allDelete/readStatus/{status}")
    @ApiOperation("按阅读状态全部删除")
    public ResponseResult<Void> allDeleteByReadStatus(@PathVariable Integer status) {
        messageService.allDeleteByReadStatus(status);
        return ResponseResult.success();
    }

    @PutMapping("/allMarkRead")
    @ApiOperation("全部标记已读")
    public ResponseResult<Void> allMarkRead() {
        messageService.allMarkRead();
        return ResponseResult.success();
    }

    @PutMapping("/batchMarkRead")
    @ApiOperation("批量标记已读")
    public ResponseResult<Void> batchMarkRead(String ids) {
        List<Long> idList = Arrays.stream(ids.split(",")).map(Long::parseLong).toList();
        messageService.batchMarkRead(idList);
        return ResponseResult.success();
    }

    @GetMapping("/countByReadStatus")
    @ApiOperation("按阅读状态统计数量")
    public ResponseResult<Long> countByReadStatus(Integer status) {
        return ResponseResult.success(messageService.countByReadStatus(status));
    }

    @GetMapping("/queryVoiceNotifyStatus")
    @ApiOperation("查询语音通知状态")
    public ResponseResult<Integer> queryVoiceNotifyStatus() {
        return ResponseResult.success(messageService.queryVoiceNotifyStatus());
    }

    @PutMapping("/updateVoiceNotifyStatus/{status}")
    @ApiOperation("更新语音通知状态")
    public ResponseResult<Void> updateVoiceNotifyStatus(@PathVariable Integer status) {
        messageService.updateVoiceNotifyStatus(status);
        return ResponseResult.success();
    }
}
