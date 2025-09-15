package com.kira.developdatamodel.exception.jwtexception;

/**
 * Token无效异常
 */
public class InvalidTokenException extends JwtException {

    public InvalidTokenException(String message) {
        super(message);
    }

    public InvalidTokenException(String message, Throwable cause) {
        super(message, cause);
    }
}
