package com.kira.developdatamodel.common.constant;

import lombok.Getter;

@Getter
public enum SecurityEnum {
    STOCK(1, "股票"), // 股票
    BOND(2, "债券"), // 债券
    FUND(3, "基金"), // 基金
    FUTURES(4, "期货"), // 期货
    OPTION(5, "期权"), //期权
    OTHER(6, "其他"); // 其他

    private int security_code;
    private String category;

    SecurityEnum(int security_code,  String category) {
        this.security_code = security_code;
        this.category = category;
    }

    // 根据代码获取枚举值
    public static SecurityEnum valueOfCode(int code) {
        for (SecurityEnum type : SecurityEnum.values()) {
            if (type.getSecurity_code() == code) {
                return type;
            }
        }
        throw new IllegalArgumentException("无效的证券分类代码: " + code);
    }

}
