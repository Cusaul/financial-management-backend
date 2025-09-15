package com.kira.developdatamodel.dto.portfoliodto;

import com.kira.developdatamodel.common.constant.RiskLevelEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Map;

// 投资组合分析DTO
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioAnalysisDTO {
    private Long portfolioId;
    private BigDecimal totalValue;
    private BigDecimal returnRate; // 收益率
    private RiskLevelEnum riskLevel; // 风险等级1-5
    private String riskLevelName;
    private Map<Integer, BigDecimal> assetAllocation; // 资产配置比例

}
