package com.kira.developdatamodel.exception.jwtexception;

/**
 * Token过期异常
 */
public class TokenExpiredException extends JwtException {

    public TokenExpiredException(String message) {
        super(message);
    }

    public TokenExpiredException(String message, Throwable cause) {
        super(message, cause);
    }
}
