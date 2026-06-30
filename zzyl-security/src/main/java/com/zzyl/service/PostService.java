package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.PostDto;
import com.zzyl.entity.Dept;
import com.zzyl.entity.Post;
import com.zzyl.enums.BasicEnum;
import com.zzyl.exception.BaseException;
import com.zzyl.mapper.PostMapper;
import com.zzyl.utils.NoProcessing;
import com.zzyl.vo.DeptVo;
import com.zzyl.vo.PostVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 岗位表服务类
 */
@Slf4j
@Service
public class PostService extends ServiceImpl<PostMapper, Post> {

    @Autowired
    private DeptService deptService;

    public PageBean<PostVo> pageQuery(PostDto postDto, int pageNum, int pageSize) {
        if (ObjectUtil.isEmpty(postDto.getDeptNo())) {
            throw new BaseException(BasicEnum.DEPT_NULL_EXCEPTION);
        }

        //处理部门编号
        postDto.setDeptNo(NoProcessing.processString(postDto.getDeptNo()));

        Page<Post> pager = new Page<>(pageNum, pageSize);
        this.lambdaQuery()
                .eq(StrUtil.isNotBlank(postDto.getPostNo()), Post::getPostNo, postDto.getPostNo())
                .like(StrUtil.isNotBlank(postDto.getPostName()), Post::getPostName, postDto.getPostName())
                .like(StrUtil.isNotBlank(postDto.getDeptNo()), Post::getDeptNo, postDto.getDeptNo())
                .eq(StrUtil.isNotBlank(postDto.getDataState()), Post::getDataState, postDto.getDataState())
                .orderByDesc(Post::getCreateTime)
                .page(pager);
        PageBean<PostVo> pageBean = PageBean.of(pager, PostVo.class);


        if (ObjectUtil.isNotEmpty(pageBean.getRecords())) {
            //对应部门
            List<String> deptNos = pageBean.getRecords().stream()
                    .map(PostVo::getDeptNo)
                    .collect(Collectors.toList());
            List<Dept> deptList = deptService.lambdaQuery().in(Dept::getDeptNo, deptNos).list();
            pageBean.getRecords().forEach(n -> {
                n.setCreateDay(LocalDateTimeUtil.format(n.getCreateTime(), "yyyy-MM-dd"));
                //装配部门
                deptList.forEach(d -> {
                    if (n.getDeptNo().equals(d.getDeptNo())) {
                        n.setDeptVo(BeanUtil.toBean(d, DeptVo.class));
                    }
                });
            });
        }
        return pageBean;
    }

    public List<PostVo> getPostList(PostDto postDto) {
        postDto.setDataState("0");
        List<Post> postList = this.lambdaQuery()
                .eq(StrUtil.isNotBlank(postDto.getDeptNo()), Post::getDeptNo, postDto.getDeptNo())
                .eq(StrUtil.isNotBlank(postDto.getDataState()), Post::getDataState, postDto.getDataState())
                .like(StrUtil.isNotBlank(postDto.getPostName()), Post::getPostName, postDto.getPostName())
                .eq(StrUtil.isNotBlank(postDto.getPostNo()), Post::getPostNo, postDto.getPostNo())
                .orderByAsc(Post::getSortNo)
                .orderByDesc(Post::getCreateTime)
                .list();
        return BeanUtil.copyToList(postList, PostVo.class);
    }
}
