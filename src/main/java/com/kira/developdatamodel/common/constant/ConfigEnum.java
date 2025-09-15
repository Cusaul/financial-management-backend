package com.kira.developdatamodel.common.constant;

import lombok.Getter;

@Getter
public enum ConfigEnum {
    TOKEN_SECRET_KEY("financial_management_system_jwt_secret_key_2025");

    private final String text;

    ConfigEnum(String text) {
        this.text = text;
    }
}
