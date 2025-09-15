package com.kira.developdatamodel.exception;

/**
 * 用于未查询到对象处理
 */

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
