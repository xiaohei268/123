package cn.magic.hander;

import cn.magic.constant.MessageConstant;
import cn.magic.exception.BaseException;
import cn.magic.utils.ResultVo;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;

/**
 * 全局异常处理器，处理项目中抛出的业务异常
 */
@Hidden
//SpringBoot 3.5.0整合knife4j 4.5.0 出现 Handler dispatch failed: java.lang.NoSuchMethodError: 'void org.springframework.web.method.ControllerAdviceBean.(java.lang.Object)'
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * 捕获业务异常
     * @param ex
     * @return
     */
    @ExceptionHandler
    public ResultVo exceptionHandler(BaseException ex){
        log.error("异常信息：{}", ex.getMessage());
        return ResultVo.error(ex.getMessage());
    }

    /**
     * 处理SQL异常
     * @param ex
     * @return
     */
    @ExceptionHandler
    public ResultVo exceptionHandler(SQLIntegrityConstraintViolationException ex){
        //java.sql.SQLIntegrityConstraintViolationException: Duplicate entry 'xiaowang' for key 'employee.idx_username'
        String message = ex.getMessage();
        if(message.contains("Duplicate entry")){
            String[] split = message.split(" ");
            String username = split[2];
            String msg = username + MessageConstant.ALREADY_EXISTS; // 用户已存在
            return ResultVo.error(msg);
        }else{
            return ResultVo.error(MessageConstant.UNKNOWN_ERROR); // 未知错误
        }
    }
}
