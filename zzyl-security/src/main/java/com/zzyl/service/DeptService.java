package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.constant.SuperConstant;
import com.zzyl.dto.DeptDto;
import com.zzyl.entity.Dept;
import com.zzyl.mapper.DeptMapper;
import com.zzyl.vo.DeptVo;
import com.zzyl.vo.TreeItemVo;
import com.zzyl.vo.TreeVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 部门表服务类
 */
@Slf4j
@Service
public class DeptService extends ServiceImpl<DeptMapper, Dept> {

    public TreeVo deptTreeVo(DeptDto dto) {
        //1. 查询所有的部门列表
        dto.setDataState("0");//0:启用，1:禁用
        List<Dept> deptList = baseMapper.getDeptList(dto);
        //2. 提取集合列表中的根节点部门
        Dept rootDept = CollUtil.findOneByField(deptList, "parentDeptNo", SuperConstant.ROOT_DEPT_PARENT_ID);

        //3. 在根节点的基础上，将集合列表构建成一个树形结构
        TreeItemVo treeItemVo = recursionTreeItem(rootDept, deptList);

        //4. 对树包装一次
        return TreeVo.builder()
                .items(List.of(treeItemVo))
                .build();
    }

    private TreeItemVo recursionTreeItem(Dept rootDept, List<Dept> deptList) {
        //创建根节点
        TreeItemVo treeItemVo = TreeItemVo.builder()
                .id(rootDept.getDeptNo()) //部门编号
                .label(rootDept.getDeptName()) //部门名称
                //.children()   目前无法实现
                .build();

        //获取根节点下的子节点列表
        List<Dept> childrenDeptList = deptList.stream()
                .filter(dept -> dept.getParentDeptNo().equals(rootDept.getDeptNo())).collect(Collectors.toList());

        //将List<Dept>转换成List<TreeItemVo>
        List<TreeItemVo> children = childrenDeptList.stream()
                .map(dept -> recursionTreeItem(dept, deptList)).collect(Collectors.toList());

        //补全根节点的子节点信息
        treeItemVo.setChildren(children);

        //返回
        return treeItemVo;
    }

    public List<DeptVo> getDeptList(DeptDto deptDto) {
        List<Dept> deptList = this.baseMapper.getDeptList(deptDto);
        List<DeptVo> deptVos = BeanUtil.copyToList(deptList, DeptVo.class);
        deptVos.forEach(v -> v.setCreateDay(LocalDateTimeUtil.format(v.getCreateTime(), "yyyy-MM-dd")));
        return deptVos;
    }
}
