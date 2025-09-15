package com.kira.developdatamodel.common.constant;

import lombok.Getter;

@Getter
public enum TimeOutEnum {
    JWT_TIME_OUT(24); // 24小时

    private final int timeOut;

    TimeOutEnum(int timeOut) {
        this.timeOut = timeOut;
    }
}


