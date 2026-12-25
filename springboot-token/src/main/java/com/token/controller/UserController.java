package com.token.controller;

import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.token.model.SysUser;
import com.token.util.AuthUserUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: laizc
 * @date: 2026/12/22
 * @desc: 用户登录，退出
 */
@RestController
@RequestMapping("/user")
public class UserController {

    //  http://localhost:8080/user/login?username=jeremy&password=123456
    // 登录
    @GetMapping("/login")
    public SaTokenInfo login(String username,String password){
        if ("jeremy".equals(username) && "123456".equals(password)){
            Long id = 10001L;
            StpUtil.login(id);
            SysUser sysUser = new SysUser();
            sysUser.setPassword("123456");
            sysUser.setUsername("jeremy");
            sysUser.setPhone("1387878999933");
            sysUser.setName("小赖");
            sysUser.setId(id);
            AuthUserUtils.setUserInfo(sysUser);
            return StpUtil.getTokenInfo();
        }
        return null;
    }

    // 查询登录状态
    @GetMapping("/isLogin")
    public String isLogin(){
        String tokenValue = StpUtil.getTokenValue();
        String tokenName = StpUtil.getTokenName();
        return "当前会话是否登录：" + StpUtil.isLogin() + ",tokenName:" + tokenName + ",tokenValue:" + tokenValue;
    }

    // 查询 token 信息
    @GetMapping("/tokenInfo")
    public SaTokenInfo tokenInfo(){
        return StpUtil.getTokenInfo();
    }

    // 查询用户信息
    @GetMapping("/userInfo")
    public SysUser userInfo(){
        SysUser sysUser = AuthUserUtils.getUserInfo();
        return sysUser;
    }



    // 注销
    @GetMapping("/logout")
    public String logout(){
        StpUtil.logout();
        return "注销成功";
    }



}
