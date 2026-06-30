package com.zzyl.controller.security;

import cn.hutool.core.util.StrUtil;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.LoginDto;
import com.zzyl.entity.User;
import com.zzyl.entity.UserRole;
import com.zzyl.service.UserService;
import com.zzyl.utils.JwtUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/security")
@Api(tags = "后台登录")
public class LoginController {

    @Autowired
    private UserService userService;

    @Autowired
    private com.zzyl.service.UserRoleService userRoleService;

    @Autowired
    private com.zzyl.service.RoleService roleService;

    @PostMapping("/login")
    @ApiOperation("账号密码登录")
    public ResponseResult<Map<String, Object>> login(@RequestBody LoginDto dto) {
        User user = userService.lambdaQuery()
                .eq(User::getUsername, dto.getUsername())
                .one();
        if (user == null) {
            return ResponseResult.error("用户名或密码错误");
        }
        if (!StrUtil.equals(dto.getPassword(), user.getPassword())) {
            return ResponseResult.error("用户名或密码错误");
        }
        if ("1".equals(user.getDataState())) {
            return ResponseResult.error("用户已被停用，请联系管理员");
        }
        List<com.zzyl.entity.UserRole> userRoles = userRoleService.lambdaQuery()
                .eq(com.zzyl.entity.UserRole::getUserId, user.getId())
                .list();
        List<Long> roleIds = userRoles.stream().map(UserRole::getRoleId).toList();
        List<com.zzyl.entity.Role> roles = roleService.lambdaQuery()
                .in(com.zzyl.entity.Role::getId, roleIds)
                .list();
        Set<String> roleLabels = roles.stream().map(com.zzyl.entity.Role::getLabel).collect(Collectors.toSet());

        Map<String, Object> claims = new HashMap<>();
        claims.put("id", user.getId());
        claims.put("username", user.getUsername());
        claims.put("roles", roleLabels);
        String token = JwtUtil.createJWT(claims);

        Map<String, Object> result = new HashMap<>();
        result.put("userToken", token);
        result.put("id", user.getId().toString());
        result.put("username", user.getUsername());
        result.put("realName", user.getRealName());
        result.put("avatar", user.getAvatar());
        result.put("roles", roleLabels);
        result.put("deptNo", user.getDeptNo());
        result.put("postNo", user.getPostNo());
        return ResponseResult.success(result);
    }
}
