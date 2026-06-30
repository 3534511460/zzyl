package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.RoleDto;
import com.zzyl.dto.RolePageReqDto;
import com.zzyl.entity.Role;
import com.zzyl.entity.RoleResource;
import com.zzyl.entity.UserRole;
import com.zzyl.mapper.RoleMapper;
import com.zzyl.vo.RoleVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
public class RoleService extends ServiceImpl<RoleMapper, Role> {

    public PageBean<RoleVo> pageQuery(RolePageReqDto dto) {
        //1. 构建分页对象
        int pageNum = dto.getPageNum() != null ? dto.getPageNum() : 1;
        int pageSize = dto.getPageSize() != null ? dto.getPageSize() : 10;
        Page<Role> pager = new Page<>(pageNum, pageSize);
        //2. 分页查询
        this.lambdaQuery()
                .like(StrUtil.isNotBlank(dto.getRoleName()), Role::getRoleName, dto.getRoleName())
                .eq(StrUtil.isNotBlank(dto.getDataState()), Role::getDataState, dto.getDataState())
                .orderByDesc(Role::getSortNo)
                .page(pager);
        //3. 返回数据
        return PageBean.of(pager, RoleVo.class);
    }

    @Autowired
    private RoleResourceService roleResourceService;

    public Set<String> getCheckResourceNoByRoleId(Long roleId) {
        //SQL语句，查哪表 select resource_no from sys_role_resource where role_id=?
        return roleResourceService.lambdaQuery()
                .select(RoleResource::getResourceNo)
                .eq(RoleResource::getRoleId, roleId)
                .list()
                .stream()
                .map(RoleResource::getResourceNo)
                .collect(Collectors.toSet());
    }

    @Transactional
    public void updateRole(RoleDto dto) {
        //1. 更新角色基本信息，操作sys_role
        Role role = BeanUtil.toBean(dto, Role.class);
        role.setUpdateTime(LocalDateTime.now());
        this.updateById(role);

        //2. 更新角色对应的资源，操作sys_role_resource
        if (ObjectUtil.isNull(dto.getCheckedResourceNos())) {
            return;
        }

        //先删除角色与资源的对应关系（旧数据）
        roleResourceService.lambdaUpdate().eq(RoleResource::getRoleId, dto.getId()).remove();

        //再删除角色与资源的对应关系（新数据）   String -> RoleResource
        Arrays.stream(dto.getCheckedResourceNos()).forEach(resourceNo -> {
            //将 资源编号 转换成  RoleResource 对象
            RoleResource roleResource = RoleResource.builder()
                    .roleId(dto.getId())
                    .resourceNo(resourceNo)
                    .dataState("0")//0启用  1禁用
                    .build();
            //添加
            roleResourceService.save(roleResource);
        });
    }
}
