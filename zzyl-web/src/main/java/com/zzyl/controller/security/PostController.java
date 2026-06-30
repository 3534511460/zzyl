package com.zzyl.controller.security;

import cn.hutool.core.bean.BeanUtil;
import com.zzyl.base.PageBean;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.PostDto;
import com.zzyl.entity.Post;
import com.zzyl.service.PostService;
import com.zzyl.vo.PostVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Api(tags = "岗位管理")
@RestController
@RequestMapping({"/post", "/system/post"})
public class PostController {

    @Autowired
    private PostService postService;

    @PostMapping("/page/{pageNum}/{pageSize}")
    @ApiOperation("岗位分页")
    public ResponseResult<PageBean<PostVo>> pageQuery(@RequestBody PostDto postDto,
                                                      @PathVariable("pageNum") int pageNum,
                                                      @PathVariable("pageSize") int pageSize) {
        PageBean<PostVo> pageBean = postService.pageQuery(postDto, pageNum, pageSize);
        return ResponseResult.success(pageBean);
    }

    @PostMapping("/list")
    @ApiOperation("岗位列表")
    public ResponseResult<List<PostVo>> getPostList(@RequestBody PostDto postDto) {
        List<PostVo> postVoList = postService.getPostList(postDto);
        return ResponseResult.success(postVoList);
    }

    @GetMapping("/optionselect")
    @ApiOperation("岗位下拉选项")
    public ResponseResult<List<PostVo>> optionSelect() {
        PostDto dto = new PostDto();
        dto.setDataState("0");
        return ResponseResult.success(postService.getPostList(dto));
    }

    @GetMapping("/{postId}")
    @ApiOperation("获取岗位详情")
    public ResponseResult<PostVo> getPostDetails(@PathVariable Long postId) {
        Post post = postService.getById(postId);
        return ResponseResult.success(BeanUtil.toBean(post, PostVo.class));
    }

    @PutMapping
    @ApiOperation("新增岗位")
    public ResponseResult<Void> addPost(@RequestBody PostDto dto) {
        postService.save(BeanUtil.toBean(dto, Post.class));
        return ResponseResult.success();
    }

    @PatchMapping
    @ApiOperation("编辑岗位")
    public ResponseResult<Void> editPost(@RequestBody PostDto dto) {
        Post post = BeanUtil.toBean(dto, Post.class);
        postService.updateById(post);
        return ResponseResult.success();
    }

    @PatchMapping("/is_enable")
    @ApiOperation("启用/禁用岗位")
    public ResponseResult<Void> postEnable(@RequestBody PostDto dto) {
        Post post = new Post();
        post.setId(dto.getId());
        post.setDataState(dto.getDataState());
        postService.updateById(post);
        return ResponseResult.success();
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除岗位")
    public ResponseResult<Void> delPost(@PathVariable Long id) {
        postService.removeById(id);
        return ResponseResult.success();
    }
}
