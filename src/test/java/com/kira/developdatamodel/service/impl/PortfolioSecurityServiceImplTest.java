package com.kira.developdatamodel.service.impl;

import com.kira.developdatamodel.dto.portfoliosecuritydto.PortfolioSecurityDTO;
import com.kira.developdatamodel.entity.Portfolio;
import com.kira.developdatamodel.entity.PortfolioSecurity;
import com.kira.developdatamodel.entity.Security;
import com.kira.developdatamodel.exception.BusinessException;
import com.kira.developdatamodel.exception.ResourceNotFoundException;
import com.kira.developdatamodel.repository.PortfolioRepository;
import com.kira.developdatamodel.repository.PortfolioSecurityRepository;
import com.kira.developdatamodel.repository.SecurityRepository;

import java.math.BigDecimal;
import java.util.Optional;

// JUnit 5 核心注解和断言
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.*;

// Mockito 注解和工具类
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PortfolioSecurityServiceImplTest {

    @Mock
    private PortfolioRepository portfolioRepository;

    @Mock
    private SecurityRepository securityRepository;

    @Mock
    private PortfolioSecurityRepository portfolioSecurityRepository;

    @InjectMocks
    private PortfolioSecurityServiceImpl portfolioSecurityService;

    // 测试1：购买数量为0或负数 → 抛出BusinessException
    @Test
    void buyMoreSecurities_InvalidQuantity_ThrowsException() {
        // 准备参数（数量为-1，非法）
        Long portfolioId = 1L;
        Long securityId = 1L;
        int invalidQuantity = -1;
        BigDecimal price = new BigDecimal("100.0");

        // 执行并验证异常
        assertThrows(BusinessException.class, () -> {
            portfolioSecurityService.buyMoreSecurities(portfolioId, securityId, invalidQuantity, price);
        }, "预期抛出“购买数量必须大于0”的异常");
    }

    // 测试2：投资组合不存在 → 抛出ResourceNotFoundException
    @Test
    void buyMoreSecurities_PortfolioNotFound_ThrowsException() {
        // 准备参数
        Long portfolioId = 999L; // 不存在的ID
        Long securityId = 1L;
        int quantity = 5;
        BigDecimal price = new BigDecimal("100.0");

        // 模拟：查询投资组合返回空
        when(portfolioRepository.findById(portfolioId)).thenReturn(Optional.empty());

        // 执行并验证异常
        assertThrows(ResourceNotFoundException.class, () -> {
            portfolioSecurityService.buyMoreSecurities(portfolioId, securityId, quantity, price);
        }, "预期抛出“投资组合不存在”的异常");
    }

    // 测试3：已存在证券 → 数量正确累加
    @Test
    void buyMoreSecurities_ExistingSecurity_QuantityAdded() {
        // 准备数据
        Long portfolioId = 1L;
        Long securityId = 1L;
        int existingQty = 3; // 已持有数量
        int buyQty = 2; // 新购买数量
        BigDecimal price = new BigDecimal("150.0");

        // 模拟投资组合和证券存在
        Portfolio portfolio = new Portfolio();
        portfolio.setId(portfolioId);
        when(portfolioRepository.findById(portfolioId)).thenReturn(Optional.of(portfolio));

        Security security = new Security();
        security.setId(securityId);
        when(securityRepository.findById(securityId)).thenReturn(Optional.of(security));

        // 模拟已存在的证券记录
        PortfolioSecurity existingPs = new PortfolioSecurity();
        existingPs.setId(1L);
        existingPs.setPortfolio(portfolio);
        existingPs.setSecurity(security);
        existingPs.setQuantity(existingQty);
        when(portfolioSecurityRepository.findByPortfolioIdAndSecurityId(portfolioId, securityId))
                .thenReturn(Optional.of(existingPs));

        // 模拟保存操作（返回更新后的对象）
        when(portfolioSecurityRepository.save(any(PortfolioSecurity.class))).thenAnswer(invocation -> {
            PortfolioSecurity updated = invocation.getArgument(0);
            assertEquals(existingQty + buyQty, updated.getQuantity()); // 验证保存前数量已更新
            return updated;
        });

        // 执行购买
        PortfolioSecurityDTO result = portfolioSecurityService.buyMoreSecurities(portfolioId, securityId, buyQty, price);

        // 验证结果
        assertEquals(existingQty + buyQty, result.getQuantity()); // 最终数量正确
        assertEquals(price, result.getPurchasePrice()); // 价格更新正确
    }
}

