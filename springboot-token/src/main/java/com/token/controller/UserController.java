package com.token.controller;

import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: laizc
 * @date: 2026/12/22
 * @desc:
 */
@RestController
@RequestMapping("/user")
public class UserController {

    //  http://localhost:8080/user/login?username=jeremy&password=123456
    // 登录
    @GetMapping("/login")
    public String login(String username,String password){
        if ("jeremy".equals(username) && "123456".equals(password)){
            StpUtil.login(username);
            return "success";
        }
        return "fail";
    }

    // 查询登录状态
    @GetMapping("/isLogin")
    public String isLogin(){
        String tokenValue = StpUtil.getTokenValue();
        String tokenName = StpUtil.getTokenName();
        return "当前会话是否登录：" + StpUtil.isLogin();
    }

    // 查询 token 信息
    @GetMapping("/tokenInfo")
    public SaTokenInfo tokenInfo(){
        return StpUtil.getTokenInfo();
    }

    // 注销
    @GetMapping("/logout")
    public String logout(){
        StpUtil.logout();
        return "注销成功";
    }



}
