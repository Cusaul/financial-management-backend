package com.kira.developdatamodel.exception;

import com.kira.developdatamodel.common.constant.JwtCodeEnum;
import com.kira.developdatamodel.dto.ResponseDTO;
import com.kira.developdatamodel.exception.jwtexception.InvalidTokenException;
import com.kira.developdatamodel.exception.jwtexception.JwtException;
import com.kira.developdatamodel.exception.jwtexception.TokenExpiredException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // HTTP状态码404，资源未找到
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ResponseDTO<Void>> handleResourceNotFoundException(ResourceNotFoundException e) {
        ResponseDTO<Void> response = ResponseDTO.error(HttpStatus.NOT_FOUND.value(), e.getMessage());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // HTTP状态码409，请求包含冲突
    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ResponseDTO<Void>> handleDuplicateResourceException(DuplicateResourceException e) {
        ResponseDTO<Void> response = ResponseDTO.error(HttpStatus.CONFLICT.value(), e.getMessage());
        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    // HTTP 状态码400，表示客户端请求有误
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ResponseDTO<Void>> handleBusinessException(BusinessException e) {
        ResponseDTO<Void> response = ResponseDTO.error(HttpStatus.BAD_REQUEST.value(), e.getMessage());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // HTTP 状态码500，服务器内部错误
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseDTO<Void>> handleGenericException(Exception e) {
        ResponseDTO<Void> response = ResponseDTO.error(HttpStatus.INTERNAL_SERVER_ERROR.value(), "系统异常：" + e.getMessage());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // 处理通用JWT异常（601）：如解析失败、格式错误等
    @ExceptionHandler(JwtException.class)
    public ResponseEntity<ResponseDTO<Void>> handleJwtException(JwtException e) {
        ResponseDTO<Void> response = ResponseDTO.error(JwtCodeEnum.JWT_EXCEPTION_CODE.getJwtCode(), e.getMessage());
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }

    // 处理Token过期异常（602)
    @ExceptionHandler(TokenExpiredException.class)
    public ResponseEntity<ResponseDTO<Void>> handleTokenExpiredException(TokenExpiredException e) {
        ResponseDTO<Void> response = ResponseDTO.error(JwtCodeEnum.Token_Expired_CODE.getJwtCode(), e.getMessage());
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }

    // 处理Token无效异常（603）：如签名错误、被篡改等
    @ExceptionHandler(InvalidTokenException.class)
    public ResponseEntity<ResponseDTO<Void>> handleInvalidTokenException(InvalidTokenException e) {
        ResponseDTO<Void> response = ResponseDTO.error(JwtCodeEnum.Invalid_Token_CODE.getJwtCode(), e.getMessage());
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ResponseDTO<Void>> handleUsernameNotFoundException(UsernameNotFoundException e) {
        ResponseDTO<Void> response = ResponseDTO.error(HttpStatus.UNAUTHORIZED.value(), e.getMessage());
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }
}
