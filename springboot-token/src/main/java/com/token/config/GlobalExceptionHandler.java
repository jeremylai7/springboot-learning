package com.token.config;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotRoleException;
import cn.dev33.satoken.util.SaResult;
import org.springframework.http.HttpStatus;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

/**
 * @author: laizc
 * @date: 2026/12/22
 * @desc:
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotRoleException.class)
    public SaResult handleException(NotRoleException ex) {
        ex.printStackTrace();
        return SaResult.error(ex.getMessage());
    }

    @ExceptionHandler(NotLoginException.class)
    public SaResult handleException(NotLoginException ex) {
        ex.printStackTrace();
        return SaResult.error(ex.getMessage());
    }

}
