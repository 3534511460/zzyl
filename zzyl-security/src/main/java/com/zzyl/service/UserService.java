package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.UserDto;
import com.zzyl.entity.*;
import com.zzyl.mapper.UserMapper;
import com.zzyl.utils.JwtUtil;
import com.zzyl.utils.NoProcessing;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.LoginVo;
import com.zzyl.vo.UserVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 用户表服务类
 */
@Slf4j
@Service
public class UserService extends ServiceImpl<UserMapper, User> {

    @Autowired
    private UserRoleService userRoleService;
    @Autowired
    private RoleService roleService;

    public PageBean<UserVo> pageQuery(Integer pageNum, Integer pageSize, UserDto dto) {
        String deptNo = NoProcessing.processString(dto.getDeptNo());
        dto.setDeptNo(deptNo);

        Page<UserVo> pager = new Page<>(pageNum, pageSize);
        this.getBaseMapper().pageQuery(pager, dto);
        pager.getRecords().forEach(userVo -> {
            List<UserRole> urs = userRoleService.lambdaQuery()
                    .eq(UserRole::getUserId, userVo.getId())
                    .list();

            List<String> roleIds = CollUtil.getFieldValues(urs, "roleId", String.class);
            List<Role> rs = roleService.lambdaQuery().in(Role::getId, roleIds).list();
            List<String> roleNames = CollUtil.getFieldValues(rs, "roleName", String.class);

            userVo.setRoleVoIds(Set.copyOf(roleIds));
            userVo.setRoleLabels(Set.copyOf(roleNames));
        });

        return PageBean.of(pager);
    }

    public List<UserVo> getUserList(UserDto dto) {
        if (StrUtil.isNotBlank(dto.getDeptNo())) {
            dto.setDeptNo(NoProcessing.processString(dto.getDeptNo()));
        }
        List<User> userList = this.lambdaQuery()
                .like(StrUtil.isNotBlank(dto.getDeptNo()), User::getDeptNo, dto.getDeptNo())
                .list();
        return BeanUtil.copyToList(userList, UserVo.class);
    }

    @Autowired
    private DeptService deptService;
    @Autowired
    private PostService postService;

    public UserVo getCurrentUser() {
        Long userId = RequestHolder.getCurrentUserId();
        if (userId == null) return null;
        User user = this.getById(userId);
        if (user == null) return null;
        UserVo userVo = BeanUtil.toBean(user, UserVo.class);

        List<Role> roleList = userRoleService.lambdaQuery()
                .eq(UserRole::getUserId, userId)
                .list()
                .stream()
                .map(userRole -> roleService.getById(userRole.getRoleId()))
                .toList();

        Set<String> roleNames = roleList.stream().map(Role::getRoleName).collect(Collectors.toSet());
        userVo.setRoleNames(roleNames);

        Dept dept = deptService.lambdaQuery().eq(Dept::getDeptNo, user.getDeptNo()).one();
        if (dept != null) {
            userVo.setDeptName(dept.getDeptName());
        }

        Post post = postService.lambdaQuery().eq(Post::getPostNo, user.getPostNo()).one();
        if (post != null) {
            userVo.setPostName(post.getPostName());
        }

        return userVo;
    }

    public LoginVo getLoginInfo() {
        Long userId = RequestHolder.getCurrentUserId();
        if (userId == null) return null;
        User user = this.getById(userId);
        if (user == null) return null;
        LoginVo loginVo = BeanUtil.toBean(user, LoginVo.class);

        List<UserRole> userRoles = userRoleService.lambdaQuery()
                .eq(UserRole::getUserId, userId)
                .list();
        List<String> roleIds = CollUtil.getFieldValues(userRoles, "roleId", String.class);
        List<Role> roles = roleService.lambdaQuery().in(Role::getId, roleIds).list();
        List<String> roleLabels = CollUtil.getFieldValues(roles, "label", String.class);
        loginVo.setUserToken(JwtUtil.createJWT(
                new java.util.HashMap<>() {{
                    put("id", user.getId());
                    put("username", user.getUsername());
                    put("roles", roleLabels);
                }}
        ));
        return loginVo;
    }

    public void addUser(UserDto dto) {
        User user = BeanUtil.toBean(dto, User.class);
        user.setPassword("888itcast.CN764%...");
        user.setDataState("0");
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        user.setCreateBy(RequestHolder.getCurrentUserId());
        user.setUpdateBy(RequestHolder.getCurrentUserId());
        this.save(user);

        if (CollUtil.isNotEmpty(dto.getRoleVoIds())) {
            dto.getRoleVoIds().forEach(roleId -> {
                UserRole userRole = new UserRole();
                userRole.setUserId(user.getId());
                userRole.setRoleId(Long.valueOf(roleId));
                userRole.setDataState("0");
                userRoleService.save(userRole);
            });
        }
    }

    public void updateUser(UserDto dto) {
        User user = BeanUtil.toBean(dto, User.class);
        user.setUpdateTime(LocalDateTime.now());
        user.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(user);

        if (dto.getRoleVoIds() != null) {
            userRoleService.lambdaUpdate().eq(UserRole::getUserId, dto.getId()).remove();
            dto.getRoleVoIds().forEach(roleId -> {
                UserRole userRole = new UserRole();
                userRole.setUserId(dto.getId());
                userRole.setRoleId(Long.valueOf(roleId));
                userRole.setDataState("0");
                userRoleService.save(userRole);
            });
        }
    }

    public void deleteUser(Long[] userIds) {
        for (Long userId : userIds) {
            this.removeById(userId);
            userRoleService.lambdaUpdate().eq(UserRole::getUserId, userId).remove();
        }
    }

    public void resetPassword(Long userId) {
        User user = new User();
        user.setId(userId);
        user.setPassword("888itcast.CN764%...");
        user.setUpdateTime(LocalDateTime.now());
        user.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(user);
    }

    public void enableUser(Long id, String dataState) {
        User user = new User();
        user.setId(id);
        user.setDataState(dataState);
        user.setUpdateTime(LocalDateTime.now());
        user.setUpdateBy(RequestHolder.getCurrentUserId());
        this.updateById(user);
    }

    public void updatePersonal(UserDto dto) {
        Long userId = RequestHolder.getCurrentUserId();
        User user = BeanUtil.toBean(dto, User.class);
        user.setId(userId);
        user.setUpdateTime(LocalDateTime.now());
        this.updateById(user);
    }

    public void modifyPasswords(String oldPw, String newPw) {
        Long userId = RequestHolder.getCurrentUserId();
        User user = this.getById(userId);
        if (!StrUtil.equals(oldPw, user.getPassword())) {
            throw new RuntimeException("原密码错误");
        }
        User updateUser = new User();
        updateUser.setId(userId);
        updateUser.setPassword(newPw);
        updateUser.setUpdateTime(LocalDateTime.now());
        this.updateById(updateUser);
    }

    public void validatePassword(String password) {
        Long userId = RequestHolder.getCurrentUserId();
        User user = this.getById(userId);
        if (!StrUtil.equals(password, user.getPassword())) {
            throw new RuntimeException("密码验证失败");
        }
    }
}
