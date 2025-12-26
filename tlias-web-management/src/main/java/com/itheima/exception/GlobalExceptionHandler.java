package com.itheima.exception;

import com.itheima.controller.DeptController;
import com.itheima.pojo.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


/*
* 定义一个全局异常处理器
* */

@RestControllerAdvice // 表示当前类是一个全局异常处理器
public class GlobalExceptionHandler {
    private static final org.slf4j.Logger log  = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler// 指定能够处理的异常类型
    public Result handleException(Exception e){
        log.error("程序出现异常",e);
        return Result.error("服务器异常,请联系王哥~");
    }

    //处理异常
    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e){ //方法形参中指定能够处理的异常类型
        log.error("程序出现异常",e); //记录异常信息
        String message = e.getMessage();
        int i = message.indexOf("Duplicate entry");
        String errMsg = message.substring(i);
        String[] arr = errMsg.split(" ");
        return Result.error(arr[2]  + "已存在"); //返回错误信息
    }
}
