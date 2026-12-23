package com.token.controller;

import cn.dev33.satoken.stp.StpUtil;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author: laizc
 * @date: 2026/12/22
 * @desc: 获取权限
 */
@RestController
@RequestMapping("/permission")
public class PermissionController {

    @GetMapping("/check")
    public List<String> checkPermission(){
        // 获取当前账号权限集合
        List<String> permissionList = StpUtil.getPermissionList();
        // 判断是否含有指定权限
        boolean hasPermission = StpUtil.hasPermission("user.add");
        // 检验是否含有指定权限，没有就抛出异常
        StpUtil.checkPermission("user.add");
        // 是否含有权限，必须都要含有
        StpUtil.checkPermissionAnd("user.add","user.update");
        // 只需要含有一个权限即可
        StpUtil.checkPermissionOr("user.add","user.update1");
        return permissionList;
    }

    /**
     * 查看角色
     */
    @GetMapping("/role")
    public List<String> role() {
        // 获取所有的角色
        List<String> roleList = StpUtil.getRoleList();
        // 是否含有该角色
        boolean hasRole = StpUtil.hasRole("admin");
        // 是否有该角色，没有就报错
        StpUtil.checkRole("admin");
        // 必须都含有所有的角色，否则报错
        StpUtil.checkRoleAnd("admin","super-admin");
        // 一个角色即可通过
        StpUtil.checkRoleOr("admin","super-admin1");
        return roleList;

    }
}

