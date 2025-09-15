package com.kira.developdatamodel.controller;

import com.kira.developdatamodel.dto.ResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * 返回给客户端的HTTP响应
 */

public abstract class BaseController {

    protected <T> ResponseEntity<ResponseDTO<T>> success(T data) {
        ResponseDTO<T> response = ResponseDTO.success(data);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    protected <T> ResponseEntity<ResponseDTO<T>> success(String message, T data) {
        ResponseDTO<T> response = ResponseDTO.success(message, data);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    protected <T> ResponseEntity<ResponseDTO<T>> created(T data) {
        ResponseDTO<T> response = ResponseDTO.success("创建成功", data);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    protected <T> ResponseEntity<ResponseDTO<T>> error(String message) {
        ResponseDTO<T> response = ResponseDTO.error(message);
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    protected <T> ResponseEntity<ResponseDTO<T>> error(int status, String message) {
        ResponseDTO<T> response = ResponseDTO.error(status, message);
        return new ResponseEntity<>(response, HttpStatus.valueOf(status));
    }
}
