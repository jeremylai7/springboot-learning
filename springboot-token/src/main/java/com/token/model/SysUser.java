package com.token.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author: laizc
 * @date: 2026/12/25
 * @desc:
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SysUser {

    private Long id;

    private String username;

    private String name;

    private String password;

    private String phone;
}
