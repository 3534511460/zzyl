package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.constant.SuperConstant;
import com.zzyl.dto.ResourceDto;
import com.zzyl.entity.Resource;
import com.zzyl.entity.RoleResource;
import com.zzyl.enums.BasicEnum;
import com.zzyl.exception.BaseException;
import com.zzyl.mapper.ResourceMapper;
import com.zzyl.utils.NoProcessing;
import com.zzyl.utils.RequestHolder;
import com.zzyl.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ResourceService extends ServiceImpl<ResourceMapper, Resource> {


    public List<MenuVo> getMyMenus() {
        Long userId = RequestHolder.getCurrentUserId();
        //查询数据
        List<MenuVo> menuVoList = this.baseMapper.getMyMenus(userId);
        //构建 parentNo -> List<MenuVo> 的映射
        Map<String, List<MenuVo>> parentMap = menuVoList.stream()
                .collect(Collectors.groupingBy(MenuVo::getParentResourceNo));

        //递归构建我的菜单信息
        buildTree(menuVoList, parentMap);
        return parentMap.get(SuperConstant.ROOT_RESOURCE_PARENT_ID);
    }

    /**
     * 递归构建我的菜单信息
     */
    private void buildTree(List<MenuVo> menuVoList, Map<String, List<MenuVo>> parentMap) {
        menuVoList.forEach(menuVo -> {
            //补全数据
            menuVo.setMeta(MenuMetaVo.builder().title(menuVo.getName()).build());
            menuVo.setRedirect("/" + menuVo.getName());
            //根据当前资源编号查询子资源
            List<MenuVo> childrenList = parentMap.get(menuVo.getResourceNo());
            if (CollUtil.isNotEmpty(childrenList)) {
                buildTree(childrenList, parentMap);
                menuVo.setChildren(childrenList);
            }
        });
    }

    public List<ResourceVo> getAllResource(ResourceDto dto) {
        if (StrUtil.isNotBlank(dto.getParentResourceNo())) {
            dto.setParentResourceNo(NoProcessing.processString(dto.getParentResourceNo()));
        }
        //1. 获取所有资源对象
        List<Resource> resourceList = this.lambdaQuery()
                .eq(StrUtil.isNotBlank(dto.getResourceType()), Resource::getResourceType, dto.getResourceType())
                .like(StrUtil.isNotBlank(dto.getParentResourceNo()), Resource::getParentResourceNo, dto.getParentResourceNo())
                .eq(StrUtil.isNotBlank(dto.getDataState()), Resource::getDataState, dto.getDataState())
                .orderByAsc(Resource::getSortNo)
                .list();
        //2. 拷贝
        return BeanUtil.copyToList(resourceList, ResourceVo.class);
    }

    public TreeVo getResourceTree(ResourceDto dto) {
        //1. 获取所有资源对象
        List<Resource> resourceList = this.lambdaQuery()
                .eq(Resource::getResourceType, "m") ////m菜单 r按钮
                .eq(Resource::getDataState, "0") ////0正常 1停用
                .eq(StrUtil.isNotBlank(dto.getParentResourceNo()), Resource::getParentResourceNo, dto.getParentResourceNo())
                .list();
        //2. 获取根节点资源对象
        Resource resourceRoot = CollUtil.findOneByField(resourceList, "resourceNo", SuperConstant.ROOT_RESOURCE_PARENT_ID);
        //3. 构建TreeItemVo对象（树形结构）
        TreeItemVo treeItemVo = buildResourceTree(resourceRoot, resourceList);
        //4. 创建Vo，返回
        return TreeVo.builder()
                .items(List.of(treeItemVo))
                .build();
    }

    private TreeItemVo buildResourceTree(Resource resourceRoot, List<Resource> resourceList) {
        //构建 TreeItemVo 对象
        TreeItemVo treeItemVo = TreeItemVo.builder()
                .id(resourceRoot.getResourceNo())  //资源编号
                .label(resourceRoot.getResourceName()) //资源名称
                .build();
        //找 resourceRoot 的 子节点
        Collection<Resource> children = CollUtil.filterNew(resourceList, resource -> StrUtil.equals(resource.getParentResourceNo(), resourceRoot.getResourceNo()));
        //将集合中的Resource转换成TreeItemVo
        List<TreeItemVo> treeItemVos = children.stream().map(resource -> buildResourceTree(resource, resourceList)).collect(Collectors.toList());
        treeItemVo.setChildren(treeItemVos);
        return treeItemVo;
    }

    public void addResource(ResourceDto dto) {
        //1. 将dto数据拷贝到pojo
        Resource resource = BeanUtil.toBean(dto, Resource.class);
        //2. 设置资源编号
        Resource parentResource = this.lambdaQuery()
                .eq(Resource::getResourceNo, resource.getParentResourceNo())
                .one();
        String resourceNo = createResourceNo(resource, parentResource);
        resource.setResourceNo(resourceNo);

        //3. 添加数据
        this.save(resource);
    }

    private String createResourceNo(Resource resource, Resource parentResource) {
        //判断是否是按钮，如果是按钮，则不限制层级
        if (!StrUtil.equals(resource.getResourceType(), "r")) {
            if (NoProcessing.processString(parentResource.getResourceNo()).length() / 3 >= 5) {
                //判断资源编号是否大于三级
                //100 001 000 000 000
                //100 001 001 000 000
                //100 001 001 001 000
                //100 001 001 001 001 001
                throw new BaseException(BasicEnum.RESOURCE_DEPTH_UPPER_LIMIT);
            }
        }

        //根据父资源编号查询子资源
        ResourceDto dto = ResourceDto.builder().parentResourceNo(parentResource.getResourceNo()).build();
        List<Resource> resources = this.lambdaQuery()
                .eq(StrUtil.isNotBlank(dto.getResourceType()), Resource::getResourceType, dto.getResourceType())
                .like(StrUtil.isNotBlank(dto.getParentResourceNo()), Resource::getParentResourceNo, dto.getParentResourceNo())
                .eq(StrUtil.isNotBlank(dto.getDataState()), Resource::getDataState, dto.getDataState())
                .list();
        if (ObjectUtil.isEmpty(resources)) {
            //无下属节点，创建新的节点编号  100 001 001 001 000--->100 001 001 001 001
            return NoProcessing.createNo(parentResource.getResourceNo(), false);
        } else {
            //有下属节点，在已有的节点上追加，先获取已有节点的最大值--100001003000000
            Long maxNo = resources.stream().map(r -> Long.valueOf(r.getResourceNo())).max(Comparator.comparing(i -> i)).get();
            return NoProcessing.createNo(String.valueOf(maxNo), true);
        }
    }

    @Autowired
    private RoleResourceService roleResourceService;

    public void deleteResource(String resourceNo) {
        //判断是否有子菜单，则不能删除
        // select * from resource where parent_resource_no = ?
        Integer count = this.lambdaQuery()
                .eq(Resource::getParentResourceNo, resourceNo)
                .count().intValue();
        if (count > 0) throw new RuntimeException("存在子菜单,不允许删除");

        //如果当前菜单被角色引用，则不能删除
        //select count(1) from sys_role_resource where resource_no = #{resourceNo}
        count = roleResourceService.lambdaQuery()
                .eq(RoleResource::getResourceNo, resourceNo)
                .count().intValue();
        if (count > 0) throw new RuntimeException("菜单已分配,不允许删除");

        //菜单启用状态,不能删除
        Resource resource = this.lambdaQuery().eq(Resource::getResourceNo, resourceNo).one();
        if (resource == null || resource.getDataState().equals("0")) {//0:启用，1:禁用
            throw new RuntimeException("菜单启用状态,不能删除");
        }

        this.removeById(resource.getId());
    }

    public void updateResource(ResourceDto resourceDto) {
        resourceDto.setParentResourceNo(null); //禁止修改父节点
        //转换
        Resource resource = BeanUtil.toBean(resourceDto, Resource.class);
        this.updateById(resource);
    }

    public void isEnable(ResourceDto resourceDto) {
        //启用菜单
        if (StrUtil.equals(resourceDto.getDataState(), "0")) { //0:启用，1:禁用
            //判断父级菜单是否是禁用，如果是禁用，不允许启用
            String parentResourceNo = resourceDto.getParentResourceNo();
            Resource parentResource = this.lambdaQuery().eq(Resource::getResourceNo, parentResourceNo).one();
            if (parentResource != null && parentResource.getDataState().equals("1")) {//0:启用，1:禁用
                throw new BaseException(BasicEnum.PARENT_MENU_DISABLE);
            }
        }

        //判断是否有子菜单，如果有子菜单，则一起启用或禁用        NoProcessing.processString(resourceNo);     101202000000 -> 101202
        String resourceNo = resourceDto.getResourceNo();
        this.lambdaUpdate()
                .eq(Resource::getParentResourceNo, NoProcessing.processString(resourceNo))
                .or()
                .eq(Resource::getResourceNo, resourceNo)
                .set(Resource::getDataState, resourceDto.getDataState())
                .update();
    }
}
