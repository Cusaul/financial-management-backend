package com.kira.developdatamodel.common.constant;

import lombok.Getter;

@Getter
public enum RiskLevelEnum {

    // 1 低风险，2 中低风险，3 中等风险，4 中高风险，5 高风险
    LOW(1, "低风险", "保守型投资者可选择"),
    LOW_MEDIUM(2, "中低风险", "稳健型投资者可选择"),
    MEDIUM(3, "中等风险", "平衡型投资者可选择"),
    MEDIUM_HIGH(4, "中高风险", "成长型投资者可选择"),
    HIGH(5, "高风险", "激进型投资者可选择");

    private final int level;
    private final String name;
    private final String description;

    RiskLevelEnum(int level, String name, String description) {
        this.level = level;
        this.name = name;
        this.description = description;
    }

    public static RiskLevelEnum fromLevel(int level) {
        for (RiskLevelEnum riskLevel : RiskLevelEnum.values()) {
            if (riskLevel.getLevel() == level) {
                return riskLevel;
            }
        }
        throw new IllegalArgumentException("无效的风险等级: " + level);
    }
}
