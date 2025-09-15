package com.kira.developdatamodel.common.constant;

// 理财投资建议

import java.util.HashMap;
import java.util.Map;

public class InvestmentAdviceConstants {
    // 不同风险偏好投资建议
    public static final Map<RiskLevelEnum, String> RISK_LEVEL_ADVICE = new HashMap<>();

    static {
        RISK_LEVEL_ADVICE.put(RiskLevelEnum.LOW,
                "适合人群：保守型投资者，风险承受能力低，非常注重资金安全性。" +
                "建议配置：60%债券 + 30%货币基金 + 10%低风险理财产品。" +
                        "投资目标：本金安全，获取稳定收益。" );

        RISK_LEVEL_ADVICE.put(RiskLevelEnum.LOW_MEDIUM,
                "适合人群：稳健型投资者，希望在控制风险的前提下获取一定收益。" +
                "建议配置：40%债券 + 30%混合型基金 + 20%股票 + 10%现金。" +
                        "投资目标：稳健增值，适度承担风险。");

        RISK_LEVEL_ADVICE.put(RiskLevelEnum.MEDIUM,
                "适合人群：平衡型投资者，能够承担一定风险，追求资产稳定增长。" +
                "建议配置：30%债券 + 40%股票基金 + 25%股票 + 5%现金。" +
                        "投资目标：平衡风险与收益，追求中等收益。" );

        RISK_LEVEL_ADVICE.put(RiskLevelEnum.MEDIUM_HIGH,
                "适合人群：成长型投资者，风险承受能力较强，追求资产快速增值。" +
                "建议配置：20%债券 + 30%股票基金 + 45%股票 + 5%其他投资品。" +
                        "投资目标：追求较高收益，承受较高风险。" );

        RISK_LEVEL_ADVICE.put(RiskLevelEnum.HIGH,
                "适合人群：激进型投资者，风险承受能力强，愿意以高风险追求高回报。" +
                "建议配置：10%债券 + 20%股票基金 + 60%股票 + 10%高风险投资品。" +
                        "投资目标：追求高收益，能够承受较大波动。" );
    }

    // 风险不匹配时
    public static final Map<String, String> RISK_MISMATCH_ADVICE = new HashMap<>();

    static {
        RISK_MISMATCH_ADVICE.put("HIGHER",
                "您目前的投资组合风险等级高于您的风险偏好。" +
                        "建议：增加低风险资产配置（如债券、货币基金），减少高风险资产（如股票、期货）。" +
                        "调整方向：向稳健型配置转变，确保投资组合与您的风险承受能力匹配。");

        RISK_MISMATCH_ADVICE.put("LOWER",
                "您目前的投资组合风险等级低于您的风险偏好。" +
                        "建议：适度增加高风险资产配置（如优质股票、成长型基金），提高预期收益。" +
                        "调整方向：向积极型配置转变，充分发挥您的风险承受能力优势。");
    }

    // 投资组合优化
    public static final String PORTFOLIO_OPTIMIZATION_ADVICE =
            "投资组合优化建议：\n" +
                    "1. 定期再平衡：建议您每半年检查一次资产配置，偏离目标配置5%以上时进行调整。\n" +
                    "2. 分散投资：避免过度集中于单一资产或行业，降低非系统性风险。\n" +
                    "3. 长期持有：坚持长期投资理念，避免频繁交易，降低交易成本。\n" +
                    "4. 定期评估：定期评估投资组合表现，根据市场变化调整投资策略。\n" +
                    "5. 风险控制：设置止损点，控制单一投资的风险敞口。";

    // 根据市场情况给出建议
    public static final Map<String, String> MARKET_TREND_ADVICE = new HashMap<>();

    static {
        MARKET_TREND_ADVICE.put("BULL", "当前市场处于牛市，建议您适度增加权益类资产配置，把握市场机会。");
        MARKET_TREND_ADVICE.put("BEAR", "当前市场处于熊市，建议您增加防御性资产配置，控制风险。");
        MARKET_TREND_ADVICE.put("FLAT", "当前市场震荡整理，建议您保持均衡配置，等待市场明确方向。");
    }
}
