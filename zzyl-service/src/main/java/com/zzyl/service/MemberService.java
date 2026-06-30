package com.zzyl.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zzyl.base.PageBean;
import com.zzyl.dto.MemberPageQueryDto;
import com.zzyl.dto.UserLoginRequestDto;
import com.zzyl.entity.Contract;
import com.zzyl.entity.Member;
import com.zzyl.entity.MemberElder;
import com.zzyl.entity.Order;
import com.zzyl.mapper.MemberMapper;
import com.zzyl.utils.JwtUtil;
import com.zzyl.vo.MemberVo;
import com.zzyl.vo.WxLoginVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MemberService extends ServiceImpl<MemberMapper, Member> {

    private static final List<String> DEFAULT_NICKNAME_PREFIX =
            List.of("生活更美好", "大桔大利", "日富一日", "好柿开花", "柿柿如意", "一椰暴富", "大柚所为", "杨梅吐气", "天生荔枝");

    @Autowired
    ContractService contractService;
    @Autowired
    OrderService orderService;
    @Autowired
    MemberElderService memberElderService;
    @Autowired
    ElderService elderService;

    public PageBean<MemberVo> pageQuery(MemberPageQueryDto dto) {

        Page<Member> pager = this.page(new Page<>(dto.getPageNum(), dto.getPageSize()));
        this.lambdaQuery().eq(StrUtil.isNotBlank(dto.getPhone()), Member::getPhone, dto.getPhone())
                .like(StrUtil.isNotBlank(dto.getNickname()), Member::getName, dto.getNickname())
                .page(pager);

        Page<MemberVo> convert = (Page<MemberVo>) pager.convert(member -> {
            MemberVo memberVo = BeanUtil.toBean(member, MemberVo.class);
            List<Contract> cs = contractService.lambdaQuery().eq(Contract::getMemberPhone, memberVo.getPhone()).list();
            memberVo.setIsSign(cs.isEmpty() ? "否" : "是");
            List<Order> orders = orderService.lambdaQuery().eq(Order::getMemberId, memberVo.getId()).list();
            memberVo.setOrderCount(orders.size());
            List<MemberElder> memberElders = memberElderService.lambdaQuery().eq(MemberElder::getMemberId, memberVo.getId()).list();
            List<String> collect = memberElders.stream().map(m -> elderService.getById(m.getElderId()).getName()).collect(Collectors.toList());
            memberVo.setElderNames(String.join(",", collect));
            return memberVo;
        });
        return PageBean.of(convert);
    }


    /**
     * 微信登录
     */
    public WxLoginVo wxLogin(UserLoginRequestDto dto) {
        //1. 向微信官方发送请求，携带4个参数，获取到用户的 openid
        //1.dto中已经接收了小程序发送的三个请求参数(code、nikeName、phoneCode)
        //2.开发者服务器无法直接解析读取这三个数据的，无法识别小程序用户的信息，只能借助于微信官方的接口
        //获取用户 openId：https://developers.weixin.qq.com/miniprogram/dev/OpenApiDoc/user-login/code2Session.html
        //调用微信官方接口，通过code临时凭证换取微信用户的唯一身份标识openid
        Map<String, Object> map = Map.of(
                "appid", "wxe9ad974610c4a813",
                "secret", "d1d3d46fa5197e3ea40935aa5c8c26f4",
                "js_code", dto.getCode(),
                "grant_type", "authorization_code"
        );
        String body = HttpUtil.get("https://api.weixin.qq.com/sns/jscode2session", map);
        //解析微信官方返回的json数据
        JSONObject jsonObj = JSONUtil.parseObj(body);
        //获取openid的值
        String openid = jsonObj.getStr("openid");
        //对openid做一个非空判断
        if (StrUtil.isBlank(openid)) {
            //说明我们调用微信官方出现问题，直接抛出运行期异常
            throw new RuntimeException("调用微信官方接口异常: " + body);
        }


        //2. 判断用户是新用户?老用户?   根据 openid 查询     新用户（保存）    老用户（不用管）
        Member member = this.lambdaQuery().eq(Member::getOpenId, openid).one();
        if (member == null) {
            //说明是新用户，添加保存操作
            member = Member.builder()
                    .openId(openid)
                    .name(RandomUtil.randomEle(DEFAULT_NICKNAME_PREFIX) + RandomUtil.randomInt(1000, 9999))
                    .build();
            this.save(member);
        }


        //3. 返回数据
        //生成jwt  token令牌
        Map<String, Object> m = new HashMap<>();
        m.put("id", member.getId());

        String token = JwtUtil.createJWT(m);   //Jwt  json  web token
        return WxLoginVo.builder()
                .nickName(member.getName())
                .token(token) //用户登陆成功标识
                .build();
    }
}
