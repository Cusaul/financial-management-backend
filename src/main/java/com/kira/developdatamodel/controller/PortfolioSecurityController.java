package com.kira.developdatamodel.controller;

import com.kira.developdatamodel.dto.ResponseDTO;
import com.kira.developdatamodel.dto.portfoliosecuritydto.PortfolioSecurityCreateDTO;
import com.kira.developdatamodel.dto.portfoliosecuritydto.PortfolioSecurityDTO;
import com.kira.developdatamodel.service.PortfolioSecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/portfolio-securities")
@RequiredArgsConstructor
public class PortfolioSecurityController extends BaseController {

    private final PortfolioSecurityService portfolioSecurityService;

    @PostMapping
    public ResponseEntity<ResponseDTO<PortfolioSecurityDTO>> addSecurityToPortfolio(@RequestBody PortfolioSecurityCreateDTO dto) {
        PortfolioSecurityDTO result = portfolioSecurityService.addSecurityToPortfolio(dto);
        return created(result);
    }

    @DeleteMapping("/portfolio/{portfolioId}/security/{securityId}")
    public ResponseEntity<ResponseDTO<Void>> removeSecurityFromPortfolio(
            @PathVariable Long portfolioId,
            @PathVariable Long securityId) {
        portfolioSecurityService.removeSecurityFromPortfolio(portfolioId, securityId);
        return success(null);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO<PortfolioSecurityDTO>> updatePortfolioSecurityId(
            @PathVariable Long id,
            @RequestBody PortfolioSecurityCreateDTO dto) {
        PortfolioSecurityDTO updated = portfolioSecurityService.updatePortfolioSecurityId(id, dto);
        return success("更新成功!", updated);
    }

    @GetMapping("/portfolio/{portfolioId}")
    public ResponseEntity<ResponseDTO<List<PortfolioSecurityDTO>>> getSecuritiesByPortfolioId(@PathVariable Long portfolioId) {
        List<PortfolioSecurityDTO> securities = portfolioSecurityService.getSecuritiesByPortfolioId(portfolioId);
        return success(securities);
    }

    @GetMapping("/security/{securityId}")
    public ResponseEntity<ResponseDTO<List<PortfolioSecurityDTO>>> getPortfoliosBySecurityId(@PathVariable Long securityId) {
        List<PortfolioSecurityDTO> portfolios = portfolioSecurityService.getSecuritiesByPortfolioId(securityId);
        return success(portfolios);
    }

    @PostMapping("/buy")
    public ResponseEntity<ResponseDTO<PortfolioSecurityDTO>> buyMoreSecurities(
            @RequestParam Long portfolioId,
            @RequestParam Long securityId,
            @RequestParam int quantity,
            @RequestParam BigDecimal price) {
        PortfolioSecurityDTO result = portfolioSecurityService.buyMoreSecurities(portfolioId, securityId, quantity, price);
        return success("购买成功", result);
    }

    @PostMapping("/sell")
    public ResponseEntity<ResponseDTO<PortfolioSecurityDTO>> sellSecurities(
            @RequestParam Long portfolioId,
            @RequestParam Long securityId,
            @RequestParam int quantity) {
        PortfolioSecurityDTO result = portfolioSecurityService.sellSecurities(portfolioId, securityId, quantity);
        return success("卖出成功", result);
    }
}