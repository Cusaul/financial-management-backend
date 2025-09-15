package com.kira.developdatamodel.common.constant;

public class Constants {

    // 业务常量
    public static final String DEFAULT_PORTFOLIO_NAME = "默认投资组合";
    public static final String ADMIN_ROLE = "ROLE_ADMIN";
    public static final String ADVISOR_ROLE = "ROLE_ADVISOR";
    public static final String CLIENT_ROLE = "ROLE_CLIENT";

    // 系统常量
    public static final String JWT_SECRET = "financial_management_system_secret_key";
    public static final long JWT_EXPIRATION = 86400000; // 24小时

    // 业务错误信息
    public static final String ERROR_EMAIL_ALREADY_EXISTS = "邮箱已被注册";
    public static final String ERROR_RESOURCE_NOT_FOUND = "资源不存在";
    public static final String ERROR_DUPLICATE_RESOURCE = "资源已存在";
    public static final String ERROR_BUSINESS_LOGIC = "业务逻辑错误";
}


