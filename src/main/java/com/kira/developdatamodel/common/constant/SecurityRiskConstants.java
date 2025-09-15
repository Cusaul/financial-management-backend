package com.kira.developdatamodel.common.constant;

import java.util.HashMap;
import java.util.Map;

public class SecurityRiskConstants {
    // 证券风险等级
    public static final Map<SecurityEnum, RiskLevelEnum> SECURITY_TYPE_RISK = new HashMap<>();

    static {
        SECURITY_TYPE_RISK.put(SecurityEnum.STOCK, RiskLevelEnum.HIGH);          // 股票  高风险
        SECURITY_TYPE_RISK.put(SecurityEnum.BOND, RiskLevelEnum.LOW);           // 债券   低风险
        SECURITY_TYPE_RISK.put(SecurityEnum.FUND, RiskLevelEnum.MEDIUM);        // 基金   中等风险
        SECURITY_TYPE_RISK.put(SecurityEnum.FUTURES, RiskLevelEnum.HIGH);       // 期货   高风险
        SECURITY_TYPE_RISK.put(SecurityEnum.OPTION, RiskLevelEnum.HIGH);        // 期权   高风险
        SECURITY_TYPE_RISK.put(SecurityEnum.OTHER, RiskLevelEnum.MEDIUM);       // 其他   中等风险
    }

    // 各类证券建议配置比例
    public static final Map<SecurityEnum, Integer> RECOMMENDED_SIZE = new HashMap<>();

    static {
        RECOMMENDED_SIZE.put(SecurityEnum.STOCK, 25);    // 股票25%
        RECOMMENDED_SIZE.put(SecurityEnum.BOND, 30);     // 债券30%
        RECOMMENDED_SIZE.put(SecurityEnum.FUND, 35);     // 基金35%
        RECOMMENDED_SIZE.put(SecurityEnum.FUTURES, 3);   // 期货3%
        RECOMMENDED_SIZE.put(SecurityEnum.OPTION, 2);    // 期权2%
        RECOMMENDED_SIZE.put(SecurityEnum.OTHER, 5);     // 其他5%
    }
}
