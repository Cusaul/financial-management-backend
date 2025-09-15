package com.kira.developdatamodel.common.constant;

import lombok.Getter;

@Getter
public enum JwtCodeEnum {
    // jwt相关异常代码 如解析失败、格式错误等
    JWT_EXCEPTION_CODE(601, "JWT令牌异常"),
    // token过期代码
    Token_Expired_CODE(602, "Token已过期"),
    // token无效代码
    Invalid_Token_CODE(603, "Token无效");

    private int jwtCode;
    private final String message;

    JwtCodeEnum(int jwtCode, String message) {
        this.jwtCode = jwtCode;
        this.message = message;
    }
}
