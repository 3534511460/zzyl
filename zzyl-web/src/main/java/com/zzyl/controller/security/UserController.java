package com.zzyl.controller.security;

import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.UserDto;
import com.zzyl.service.UserService;
import com.zzyl.vo.UserVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@Api(tags = "用户管理")
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    final UserService userService;

    @ApiOperation("用户分页")
    @PostMapping("/page/{pageNum}/{pageSize}")
    public ResponseResult<PageBean<UserVo>> pageQuery(@PathVariable Integer pageNum,
                                                      @PathVariable Integer pageSize,
                                                      @RequestBody UserDto dto) {
        PageBean<UserVo> pageBean = userService.pageQuery(pageNum, pageSize, dto);
        return ResponseResult.success(pageBean);
    }

    @PostMapping("/list")
    @ApiOperation("用户列表")
    public ResponseResult<List<UserVo>> getUserList(@RequestBody UserDto dto) {
        List<UserVo> userVoList = userService.getUserList(dto);
        return ResponseResult.success(userVoList);
    }

    @GetMapping("/current-user")
    @ApiOperation(value = "个人信息", notes = "个人信息")
    public ResponseResult<UserVo> getCurrentUser() {
        UserVo userVo = userService.getCurrentUser();
        return ResponseResult.success(userVo);
    }

    @PutMapping
    @ApiOperation("添加用户")
    public ResponseResult<Void> addUser(@RequestBody UserDto dto) {
        userService.addUser(dto);
        return ResponseResult.success();
    }

    @PatchMapping
    @ApiOperation("修改用户")
    public ResponseResult<Void> updateUser(@RequestBody UserDto dto) {
        if (dto.getId() != null) {
            userService.updateUser(dto);
        } else {
            userService.updatePersonal(dto);
        }
        return ResponseResult.success();
    }

    @DeleteMapping("/remove/{userIds}")
    @ApiOperation("删除用户")
    public ResponseResult<Void> deleteUser(@PathVariable Long[] userIds) {
        userService.deleteUser(userIds);
        return ResponseResult.success();
    }

    @PostMapping("/reset-passwords/{userId}")
    @ApiOperation("重置密码")
    public ResponseResult<Void> resetPassword(@PathVariable Long userId) {
        userService.resetPassword(userId);
        return ResponseResult.success();
    }

    @PutMapping("/is-enable/{id}/{dataState}")
    @ApiOperation("启用/禁用用户")
    public ResponseResult<Void> enableUser(@PathVariable Long id, @PathVariable String dataState) {
        userService.enableUser(id, dataState);
        return ResponseResult.success();
    }

    @PutMapping("/modify-passwords")
    @ApiOperation("修改密码")
    public ResponseResult<Void> modifyPasswords(@RequestBody Map<String, String> params) {
        userService.modifyPasswords(params.get("oldPw"), params.get("pw"));
        return ResponseResult.success();
    }

    @PutMapping("/cmodify-passwords")
    @ApiOperation("校验密码")
    public ResponseResult<Void> validatePassword(@RequestBody Map<String, String> params) {
        userService.validatePassword(params.get("pw"));
        return ResponseResult.success();
    }
}
