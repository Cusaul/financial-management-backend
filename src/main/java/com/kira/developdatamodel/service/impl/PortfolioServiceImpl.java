package com.kira.developdatamodel.service.impl;

import com.kira.developdatamodel.common.constant.*;
import com.kira.developdatamodel.dto.portfoliodto.*;
import com.kira.developdatamodel.dto.portfoliosecuritydto.PortfolioSecurityDTO;
import com.kira.developdatamodel.entity.Client;
import com.kira.developdatamodel.entity.FinancialAdvisor;
import com.kira.developdatamodel.entity.Portfolio;
import com.kira.developdatamodel.entity.PortfolioSecurity;
import com.kira.developdatamodel.exception.BusinessException;
import com.kira.developdatamodel.exception.ResourceNotFoundException;
import com.kira.developdatamodel.repository.ClientRepository;
import com.kira.developdatamodel.repository.FinancialAdvisorRepository;
import com.kira.developdatamodel.repository.PortfolioRepository;
import com.kira.developdatamodel.repository.PortfolioSecurityRepository;
import com.kira.developdatamodel.service.PortfolioSecurityService;
import com.kira.developdatamodel.service.PortfolioService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
@Accessors(chain = true)
public class PortfolioServiceImpl implements PortfolioService {

    private final PortfolioRepository portfolioRepository;
    private final ClientRepository clientRepository;
    private final FinancialAdvisorRepository financialAdvisorRepository;
    private final PortfolioSecurityRepository portfolioSecurityRepository;
    private final PortfolioSecurityService portfolioSecurityService;

    @Override
    public PortfolioDTO createPortfolio(PortfolioCreateDTO portfolioDTO) {
        // 检查客户是否存在
        Client client = clientRepository.findById(portfolioDTO.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException("客户不存在，ID: " + portfolioDTO.getClientId()));

        // 检查客户是否已有投资组合
        if (portfolioRepository.findByClientId(portfolioDTO.getClientId()).isPresent()) {
            throw new BusinessException("您已拥有投资组合! 每个id只能有一个投资组合");
        }

        // 创建投资组合
        Portfolio portfolio = new Portfolio();
        portfolio.setName(portfolioDTO.getName());
        portfolio.setClient(client);
        portfolio.setCreationDate(LocalDate.now());

        Portfolio savedPortfolio = portfolioRepository.save(portfolio);
        return convertToDTO(savedPortfolio);
    }

    @Override
    public List<PortfolioDTO> getAllPortfolios() {
        return portfolioRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // 据投资组合id获取投资组合详细信息
    @Override
    public PortfolioDTO getPortfolioById(Long id) {
        Portfolio portfolio = portfolioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("投资组合不存在，ID: " + id));
        return convertToDTO(portfolio);
    }

    // 根据客户id获取其投资组合详细信息
    @Override
    public PortfolioDTO getPortfolioByClientId(Long clientId) {
        Portfolio portfolio = portfolioRepository.findByClientId(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("客户投资组合不存在，客户ID: " + clientId));
        return convertToDTO(portfolio);
    }

    @Override
    public PortfolioDTO getPortfolioByClientPhone(String phone) {
        Portfolio portfolio = portfolioRepository.findByClientPhone(phone)
                .orElseThrow(() -> new ResourceNotFoundException("客户投资组合不存在，客户邮箱: " + phone));
        return convertToDTO(portfolio);
    }

    // 更新客户拥有的投资组合
    @Override
    public PortfolioDTO updatePortfolio(Long id, PortfolioCreateDTO portfolioDTO) {
        Portfolio portfolio = portfolioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("投资组合不存在，ID: " + id));

        // 检查客户是否存在
        Client client = clientRepository.findById(portfolioDTO.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException("客户不存在，ID: " + portfolioDTO.getClientId()));

        // 变更客户需要检查新客户是否已有投资组合
        if (!portfolio.getClient().getId().equals(client.getId()) &&
                portfolioRepository.findByClientId(client.getId()).isPresent()) {
            throw new BusinessException("新客户已拥有投资组合，一个客户只能有一个投资组合");
        }

        // 更新字段
        portfolio.setName(portfolioDTO.getName());
        portfolio.setClient(client);

        Portfolio updatedPortfolio = portfolioRepository.save(portfolio);
        return convertToDTO(updatedPortfolio);
    }

    // 删除投资组合
    @Override
    public void deletePortfolio(Long id) {
        if (!portfolioRepository.existsById(id)) {
            throw new ResourceNotFoundException("投资组合不存在，ID: " + id);
        }
        portfolioRepository.deleteById(id);
    }

    // 获取特定财务顾问的所有客户投资组合
    @Override
    public List<PortfolioDTO> getAllPortfoliosByAdvisorId(Long advisorId) {
        // 检查财务顾问是否存在
        FinancialAdvisor financialAdvisor = financialAdvisorRepository.findById(advisorId)
                .orElseThrow(() -> new ResourceNotFoundException("财务顾问不存在，ID: " + advisorId));

        // 获取该财务顾问所有客户的投资组合
        List<Client> clients = clientRepository.findByFinancialAdvisorId(advisorId);
        return clients.stream()
                .map(client -> portfolioRepository.findByClientId(client.getId()))
                .filter(java.util.Optional::isPresent)
                .map(java.util.Optional::get)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // 计算投资组合总价值
    @Override
    public PortfolioDTO calculatePortfolioValue(Long portfolioId) {
        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new ResourceNotFoundException("投资组合不存在，ID: " + portfolioId));

        List<PortfolioSecurity> securities = portfolioSecurityRepository.findByPortfolioId(portfolioId);
        BigDecimal totalValue = BigDecimal.ZERO;

        for (PortfolioSecurity ps : securities) {
            BigDecimal value = ps.getPurchasePrice().multiply(BigDecimal.valueOf(ps.getQuantity()));
            totalValue = totalValue.add(value);
        }

        portfolio.setTotalValue(totalValue);
        portfolioRepository.save(portfolio);

        return convertToDTO(portfolio);
    }

    // 投资组合分析
    @Override
    public PortfolioAnalysisDTO getPortfolioAnalysis(Long portfolioId) {
        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new ResourceNotFoundException("投资组合不存在，ID: " + portfolioId));

        List<PortfolioSecurityDTO> securities = portfolioSecurityService.getSecuritiesByPortfolioId(portfolioId);
        BigDecimal totalValue = portfolio.getTotalValue();

        // 计算各类资产配置比例
        PortfolioAnalysisDTO analysis = new PortfolioAnalysisDTO();
        analysis.setPortfolioId(portfolioId).setTotalValue(totalValue);

        // 按证券类型分组计算比例
        Map<Integer, BigDecimal> categoryDistribution = securities.stream()
                .collect(Collectors.groupingBy(
                        PortfolioSecurityDTO::getCategory,
                        Collectors.reducing(BigDecimal.ZERO,
                                PortfolioSecurityDTO::getTotalValue,
                                BigDecimal::add)
                ));

        // 计算比例
        Map<Integer, BigDecimal> assetAllocation = new HashMap<>();
        categoryDistribution.forEach((category, value) -> {
            BigDecimal percentage = value.divide(totalValue, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
            assetAllocation.put(category, percentage);
        });
        analysis.setAssetAllocation(assetAllocation);

        // 计算投资组合收益率
        analysis.setReturnRate(calculateReturnRate(portfolio, securities));

        // 评估投资组合风险等级
        RiskLevelEnum riskLevel = assessRiskLevel(securities);
        analysis.setRiskLevel(riskLevel).setRiskLevelName(riskLevel.getName());
        return analysis;
    }

    // 投资组合交易记录
    @Override
    public List<PortfolioTransactionDTO> getPortfolioTransactions(Long portfolioId, LocalDate startDate, LocalDate endDate) {
        // 验证投资组合是否存在
        if (!portfolioRepository.existsById(portfolioId)) {
            throw new ResourceNotFoundException("投资组合不存在，ID: " + portfolioId);
        }

        // TODO: 从Transaction表获取交易历史, 实现完整的交易记录功能
        return List.of();
    }

    // 投资组合报告
    @Override
    public PortfolioReportDTO generatePortfolioReport(Long portfolioId) {
        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new ResourceNotFoundException("投资组合不存在，ID: " + portfolioId));

        PortfolioAnalysisDTO analysis = getPortfolioAnalysis(portfolioId);
        List<PortfolioSecurityDTO> securities = portfolioSecurityService.getSecuritiesByPortfolioId(portfolioId);
        RiskLevelEnum riskLevel = analysis.getRiskLevel();

        PortfolioReportDTO report = new PortfolioReportDTO();
        report.setPortfolioId(portfolioId)
                .setPortfolioName(portfolio.getName())
                .setClientName(portfolio.getClient().getName())
                .setReportDate(LocalDate.now())
                .setTotalValue(analysis.getTotalValue())
                .setReturnRate(analysis.getReturnRate())
                .setRiskLevel(riskLevel.getLevel())
                .setRiskLevelName(riskLevel.getName())
                .setAssetAllocation(analysis.getAssetAllocation())
                .setSecurities(securities);

        // 计算投资期限
        long days = ChronoUnit.DAYS.between(portfolio.getCreationDate(), LocalDate.now());
        report.setInvestmentPeriod(days);

        // 添加投资建议
        report.setInvestmentAdvice(InvestmentAdviceConstants.RISK_LEVEL_ADVICE.get(riskLevel))
                .setOptimizationAdvice(InvestmentAdviceConstants.PORTFOLIO_OPTIMIZATION_ADVICE);

        // 计算资产配置偏离度
        report.setAllocationDeviation(calculateAllocationDeviation(securities));

        return report;
    }

    /**
     * 对给定投资组合的风险等级与客户风险偏好进行评估，生成风险评估
     * @param portfolioId
     * @param clientRiskLevel
     * @return
     */
    @Override
    public RiskAssessmentDTO assessRiskCompliance(Long portfolioId, int clientRiskLevel) {
        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new ResourceNotFoundException("投资组合不存在，ID: " + portfolioId));

        PortfolioAnalysisDTO analysis = getPortfolioAnalysis(portfolioId);
        ClientRiskPreference clientPreference = ClientRiskPreference.fromLevel(clientRiskLevel);
        RiskLevelEnum portfolioRisk = analysis.getRiskLevel();

        RiskAssessmentDTO assessment = new RiskAssessmentDTO();
        assessment.setPortfolioId(portfolioId)
                  .setClientRiskLevel(clientRiskLevel)
                  .setClientRiskName(clientPreference.getType())
                  .setPortfolioRiskLevel(portfolioRisk.getLevel())
                  .setPortfolioRiskName(portfolioRisk.getName());

        // 是否符合客户风险偏好 设置 ±1 偏差
        int riskDifference = Math.abs(clientRiskLevel - portfolioRisk.getLevel());
        boolean isCompliant = riskDifference <= 1;
        assessment.setCompliant(isCompliant);

        if (!isCompliant) {
            String adviceKey = clientRiskLevel < portfolioRisk.getLevel() ? "HIGHER" : "LOWER";
            assessment.setRecommendation(InvestmentAdviceConstants.RISK_MISMATCH_ADVICE.get(adviceKey));
        } else {
            assessment.setRecommendation("投资组合风险等级与客户风险偏好匹配。" +
                    "建议定期监控投资组合表现，根据市场变化适时调整。");
        }

        // 具体调整建议
        assessment.setDetailedAdvice(getDetailedRiskAdjustmentAdvice(portfolioRisk, clientPreference));

        return assessment;
    }

    // 计算投资组合收益率
    private BigDecimal calculateReturnRate(Portfolio portfolio, List<PortfolioSecurityDTO> securities) {
        // TODO: 需要获取当前市场价格来计算真实收益率
        // 简化为固定收益率
        return BigDecimal.valueOf(0.05); // 5%收益率
    }

    // 评估投资组合风险等级
    private RiskLevelEnum assessRiskLevel(List<PortfolioSecurityDTO> securities) {
        if (securities.isEmpty()) {
            return RiskLevelEnum.LOW;
        }

        BigDecimal totalValue = securities.stream()
                .map(PortfolioSecurityDTO::getTotalValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 计算加权平均风险等级
        BigDecimal weightedRisk = BigDecimal.ZERO;

        for (PortfolioSecurityDTO security : securities) {
            try {
                SecurityEnum securityType = SecurityEnum.valueOfCode(security.getCategory());
                RiskLevelEnum riskLevel = SecurityRiskConstants.SECURITY_TYPE_RISK.get(securityType);

                BigDecimal securityWeight = security.getTotalValue()
                        .divide(totalValue, 4, RoundingMode.HALF_UP);

                // 每种证券对加权风险的贡献
                BigDecimal riskContribution = BigDecimal.valueOf(riskLevel.getLevel())
                        .multiply(securityWeight);

                weightedRisk = weightedRisk.add(riskContribution);
            } catch (Exception e) {
                // 未知证券类型默认中等风险
                BigDecimal securityWeight = security.getTotalValue()
                        .divide(totalValue, 4, RoundingMode.HALF_UP);
                BigDecimal contribution = BigDecimal.valueOf(RiskLevelEnum.MEDIUM.getLevel())
                        .multiply(securityWeight);
                weightedRisk = weightedRisk.add(contribution);
            }
        }

        // 四舍五入加权风险等级
        int riskLevel = weightedRisk
                                    .setScale(0, RoundingMode.HALF_UP)
                                    .intValue();

        // 确保风险等级在有效范围内
        riskLevel = Math.max(1, Math.min(5, riskLevel)); // 风险等级限定在1-5

        return RiskLevelEnum.fromLevel(riskLevel);
    }

    // 获取详细的风险调整建议
    private String getDetailedRiskAdjustmentAdvice(RiskLevelEnum portfolioRisk, ClientRiskPreference clientPreference) {
        StringBuilder advice = new StringBuilder();

        if (portfolioRisk.getLevel() > clientPreference.getLevel()) {
            advice.append("具体调整建议：\n")
                  .append("1. 增加低风险资产：建议增加债券、货币基金等低风险资产的配置比例。\n")
                  .append("2. 减少高风险资产：适当减少股票、期货等高风险资产的配置。\n")
                  .append("3. 选择稳健型产品：可以考虑配置一些稳健型理财产品。\n");
        } else if (portfolioRisk.getLevel() < clientPreference.getLevel()) {
            advice.append("具体调整建议：\n")
                  .append("1. 增加权益类资产：适度增加优质股票、成长型基金的配置。\n")
                  .append("2. 多元化配置：可以考虑配置一些行业ETF或主题基金。\n")
                  .append("3. 长期投资：坚持长期投资理念，充分发挥复利效应。\n");
        } else {
            advice.append("维持建议：\n")
                  .append("1. 定期再平衡：建议每半年检查一次资产配置，确保风险等级稳定。\n")
                  .append("2. 关注市场变化：根据市场环境适时调整投资策略。\n")
                  .append("3. 分散投资：继续保持资产多元化，降低非系统性风险。\n");
        }

        return advice.toString();
    }

    // 资产配置偏离度
    private Map<String, BigDecimal> calculateAllocationDeviation(List<PortfolioSecurityDTO> securities) {
        Map<String, BigDecimal> deviation = new HashMap<>();

        if (securities.isEmpty()) {
            return deviation;
        }

        BigDecimal totalValue = securities.stream()
                .map(PortfolioSecurityDTO::getTotalValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 按证券类型计算实际配置比例
        Map<Integer, BigDecimal> actualAllocation = securities.stream()
                .collect(Collectors.groupingBy(
                        PortfolioSecurityDTO::getCategory,
                        Collectors.reducing(BigDecimal.ZERO,
                                PortfolioSecurityDTO::getTotalValue,
                                BigDecimal::add)
                ));

        // 计算与建议配置的偏离度
        for (Map.Entry<Integer, BigDecimal> entry : actualAllocation.entrySet()) {
            try {
                SecurityEnum securityType = SecurityEnum.valueOfCode(entry.getKey());
                // 实际配置比例
                BigDecimal actualPercentage = entry.getValue()
                        .divide(totalValue, 4, RoundingMode.HALF_UP)
                        .multiply(BigDecimal.valueOf(100));

                Integer recommended = SecurityRiskConstants.RECOMMENDED_SIZE.get(securityType);
                BigDecimal recommendedPercentage = BigDecimal.valueOf(recommended);

                // 实际配置比例与建议配置比例的偏差
                BigDecimal diff = actualPercentage.subtract(recommendedPercentage);
                deviation.put(securityType.getCategory(), diff);
            } catch (Exception e) {
                // 未知证券类型直接跳过
            }
        }

        return deviation;
    }

    // 转换方法：Entity -> DTO
    private PortfolioDTO convertToDTO(Portfolio portfolio) {
        PortfolioDTO portfolioDTO = new PortfolioDTO();
        portfolioDTO.setId(portfolio.getId());
        portfolioDTO.setName(portfolio.getName());
        portfolioDTO.setTotalValue(portfolio.getTotalValue());
        portfolioDTO.setCreationDate(portfolio.getCreationDate());
        portfolioDTO.setClientId(portfolio.getClient().getId());
        portfolioDTO.setClientName(portfolio.getClient().getName());
        portfolioDTO.setFinanceAdvisorId(portfolio.getClient().getFinancialAdvisor().getId());
        portfolioDTO.setFinanceAdvisorName(portfolio.getClient().getFinancialAdvisor().getName());

        // 获取投资组合中的证券
        List<PortfolioSecurityDTO> securities = portfolioSecurityService.getSecuritiesByPortfolioId(portfolio.getId());
        portfolioDTO.setSecurities(securities);

        return portfolioDTO;
    }
}
