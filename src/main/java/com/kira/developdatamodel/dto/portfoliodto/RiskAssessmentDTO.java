package com.kira.developdatamodel.dto.portfoliodto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

// 风险评估DTO

@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class RiskAssessmentDTO {
    private Long portfolioId;
    private int clientRiskLevel;
    private String clientRiskName;
    private int portfolioRiskLevel;
    private String portfolioRiskName;
    private boolean compliant; // 投资组合是否符合某些标准
    private String recommendation;
    private String detailedAdvice;
}
