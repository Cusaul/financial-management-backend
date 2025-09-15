package com.kira.developdatamodel.dto.portfoliodto;

import com.kira.developdatamodel.dto.portfoliosecuritydto.PortfolioSecurityDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

// 投资组合报告DTO

@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioReportDTO {
    private Long portfolioId;
    private String portfolioName;
    private String clientName;
    private LocalDate reportDate;
    private BigDecimal totalValue;
    private BigDecimal returnRate;
    private int riskLevel;
    private String riskLevelName;
    private Map<Integer, BigDecimal> assetAllocation;
    private List<PortfolioSecurityDTO> securities;
    private long investmentPeriod;
    private String investmentAdvice;
    private String optimizationAdvice;
    private Map<String, BigDecimal> allocationDeviation;
}
