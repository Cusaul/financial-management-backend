package com.kira.developdatamodel.exception;

/**
 * 处理因重复资源导致的异常
 */

public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) {
        super(message);
    }
}
