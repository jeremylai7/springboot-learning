package com.token.util;

import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.stp.StpUtil;
import com.token.model.SysUser;

/**
 * @author: laizc
 * @date: 2026/12/25
 * @desc: 用户登录权限信息
 */
public class AuthUserUtils {

    public static void setUserInfo(SysUser sysUser){
        StpUtil.getSession().set(SaSession.USER,sysUser);
    }

    public static SysUser getUserInfo() {
        SysUser sysUser = StpUtil.getSession().getModel(SaSession.USER,SysUser.class);
        return sysUser;
    }

}
