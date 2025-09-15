package com.kira.developdatamodel.controller;

import com.kira.developdatamodel.dto.ResponseDTO;
import com.kira.developdatamodel.dto.portfoliodto.*;
import com.kira.developdatamodel.service.PortfolioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/portfolios")
@RequiredArgsConstructor
public class PortfolioController extends BaseController {

    private final PortfolioService portfolioService;

    @PostMapping
    public ResponseEntity<ResponseDTO<PortfolioDTO>> createPortfolio(@RequestBody PortfolioCreateDTO portfolioDTO) {
        PortfolioDTO createdPortfolio = portfolioService.createPortfolio(portfolioDTO);
        return created(createdPortfolio);
    }

    @GetMapping
    public ResponseEntity<ResponseDTO<List<PortfolioDTO>>> getAllPortfolios() {
        List<PortfolioDTO> portfolios = portfolioService.getAllPortfolios();
        return success(portfolios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO<PortfolioDTO>> getPortfolioById(@PathVariable Long id) {
        PortfolioDTO portfolio = portfolioService.getPortfolioById(id);
        return success(portfolio);
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<ResponseDTO<PortfolioDTO>> getPortfolioByClientId(@PathVariable Long clientId) {
        PortfolioDTO portfolio = portfolioService.getPortfolioByClientId(clientId);
        return success(portfolio);
    }

    @GetMapping("/client/phone/{phone}")
    public ResponseEntity<ResponseDTO<PortfolioDTO>> getPortfolioByClientPhone(@PathVariable String phone) {
        PortfolioDTO portfolio = portfolioService.getPortfolioByClientPhone(phone);
        return success(portfolio);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO<PortfolioDTO>> updatePortfolio(
            @PathVariable Long id,
            @RequestBody PortfolioCreateDTO portfolioDTO) {
        PortfolioDTO updatedPortfolio = portfolioService.updatePortfolio(id, portfolioDTO);
        return success("投资配置更新成功!", updatedPortfolio);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO<Void>> deletePortfolio(@PathVariable Long id) {
        portfolioService.deletePortfolio(id);
        return success(null);
    }

    @GetMapping("/portfolios/{advisorId}")
    public ResponseEntity<ResponseDTO<List<PortfolioDTO>>> getAllPortfoliosByAdvisorId(@PathVariable Long advisorId) {
        List<PortfolioDTO> portfolios = portfolioService.getAllPortfoliosByAdvisorId(advisorId);
        return success(portfolios);
    }

    @GetMapping("/{portfolioId}/calculate")
    public ResponseEntity<ResponseDTO<PortfolioDTO>> calculatePortfolioValue(@PathVariable Long portfolioId) {
        PortfolioDTO portfolio = portfolioService.calculatePortfolioValue(portfolioId);
        return success(portfolio);
    }

    @GetMapping("/{portfolioId}/analysis")
    public ResponseEntity<ResponseDTO<PortfolioAnalysisDTO>> getPortfolioAnalysis(@PathVariable Long portfolioId) {
        PortfolioAnalysisDTO analysis = portfolioService.getPortfolioAnalysis(portfolioId);
        return success(analysis);
    }

    @GetMapping("/{portfolioId}/transactions")
    public ResponseEntity<ResponseDTO<List<PortfolioTransactionDTO>>> getPortfolioTransactions(
            @PathVariable Long portfolioId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        List<PortfolioTransactionDTO> transactions = portfolioService.getPortfolioTransactions(portfolioId, startDate, endDate);
        return success(transactions);
    }

    @GetMapping("/{portfolioId}/report")
    public ResponseEntity<ResponseDTO<PortfolioReportDTO>> generatePortfolioReport(@PathVariable Long portfolioId) {
        PortfolioReportDTO report = portfolioService.generatePortfolioReport(portfolioId);
        return success(report);
    }

    @PostMapping("/{portfolioId}/risk-assessment")
    public ResponseEntity<ResponseDTO<RiskAssessmentDTO>> assessRiskCompliance(
            @PathVariable Long portfolioId,
            @RequestParam int clientRiskLevel) {
        RiskAssessmentDTO assessment = portfolioService.assessRiskCompliance(portfolioId, clientRiskLevel);
        return success(assessment);
    }
}
