package com.kira.developdatamodel.service;

import com.kira.developdatamodel.dto.portfoliodto.*;

import java.time.LocalDate;
import java.util.List;

public interface PortfolioService {

    // 创建投资组合
    PortfolioDTO createPortfolio(PortfolioCreateDTO portfolioDTO);

    // 获取所有投资组合
    List<PortfolioDTO> getAllPortfolios();

    // 根据ID获取投资组合
    PortfolioDTO getPortfolioById(Long id);

    // 根据客户ID获取投资组合
    PortfolioDTO getPortfolioByClientId(Long clientId);

    // 根据客户手机获取投资组合
    PortfolioDTO getPortfolioByClientPhone(String phone);

    // 根据ID更新投资组合
    PortfolioDTO updatePortfolio(Long id, PortfolioCreateDTO portfolioDTO);

    // 根据ID删除投资组合
    void deletePortfolio(Long id);

    // 根据财务顾问ID获取所有的投资组合
    List<PortfolioDTO> getAllPortfoliosByAdvisorId(Long advisorId);

    // 计算投资组合总价值
    PortfolioDTO calculatePortfolioValue(Long portfolioId);

    // 获取投资组合资产配置分析
    PortfolioAnalysisDTO getPortfolioAnalysis(Long portfolioId);

    // 获取投资组合交易历史
    List<PortfolioTransactionDTO> getPortfolioTransactions(Long portfolioId, LocalDate startDate, LocalDate endDate);

    // 生成投资组合报告
    PortfolioReportDTO generatePortfolioReport(Long portfolioId);

    // 检查投资组合是否符合客户风险偏好
    RiskAssessmentDTO assessRiskCompliance(Long portfolioId, int clientRiskLevel);
}
