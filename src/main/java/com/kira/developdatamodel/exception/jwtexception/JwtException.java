package com.kira.developdatamodel.exception.jwtexception;

/**
 * JWT相关异常
 */

public class JwtException extends RuntimeException {

    public JwtException(String message) {
        super(message);
    }

    public JwtException(String message, Throwable cause) {
        super(message, cause);
    }
}

