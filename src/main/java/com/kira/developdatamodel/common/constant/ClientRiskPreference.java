package com.kira.developdatamodel.common.constant;

// 客户风险偏好

import lombok.Getter;

@Getter
public enum ClientRiskPreference {
    // 客户风险偏好：1保守型，2稳健型，3平衡型，4成长型，5激进型
    CONSERVATIVE(1, "保守型", "风险承受能力低，追求本金安全"),
    MODERATE(2, "稳健型", "风险承受能力较低，追求稳健收益"),
    BALANCED(3, "平衡型", "风险承受能力中等，追求风险收益平衡"),
    GROWTH(4, "成长型", "风险承受能力较高，追求资产增值"),
    AGGRESSIVE(5, "激进型", "风险承受能力高，追求高收益");

    private final int level;
    private final String type;
    private final String description;

    ClientRiskPreference(int level, String type, String description) {
        this.level = level;
        this.type = type;
        this.description = description;
    }

    public static ClientRiskPreference fromLevel(int level) {
        for (ClientRiskPreference preference : ClientRiskPreference.values()) {
            if (preference.getLevel() == level) {
                return preference;
            }
        }
        throw new IllegalArgumentException("无效的客户风险偏好等级: " + level);
    }
}
