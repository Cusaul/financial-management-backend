package com.kira.developdatamodel.service.impl;

import com.kira.developdatamodel.dto.portfoliosecuritydto.PortfolioSecurityCreateDTO;
import com.kira.developdatamodel.dto.portfoliosecuritydto.PortfolioSecurityDTO;
import com.kira.developdatamodel.entity.Portfolio;
import com.kira.developdatamodel.entity.PortfolioSecurity;
import com.kira.developdatamodel.entity.Security;
import com.kira.developdatamodel.exception.BusinessException;
import com.kira.developdatamodel.exception.ResourceNotFoundException;
import com.kira.developdatamodel.repository.PortfolioRepository;
import com.kira.developdatamodel.repository.PortfolioSecurityRepository;
import com.kira.developdatamodel.repository.SecurityRepository;
import com.kira.developdatamodel.service.PortfolioSecurityService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PortfolioSecurityServiceImpl implements PortfolioSecurityService {

    private final PortfolioSecurityRepository portfolioSecurityRepository;
    private final PortfolioRepository portfolioRepository;
    private final SecurityRepository securityRepository;

    @Override
    public PortfolioSecurityDTO addSecurityToPortfolio(PortfolioSecurityCreateDTO portfolioSecurityCreateDTO) {
        // 验证投资组合是否存在
        Portfolio portfolio = portfolioRepository.findById(portfolioSecurityCreateDTO.getPortfolioId())
                .orElseThrow(() -> new ResourceNotFoundException("投资组合不存在，ID: " + portfolioSecurityCreateDTO.getPortfolioId()));

        // 验证证券是否存在
        Security security = securityRepository.findById(portfolioSecurityCreateDTO.getSecurityId())
                .orElseThrow(() -> new ResourceNotFoundException("证券不存在，ID: " + portfolioSecurityCreateDTO.getSecurityId()));

        // 检查投资组合中是否已包含该证券
        portfolioSecurityRepository
                .findByPortfolioIdAndSecurityId(portfolioSecurityCreateDTO.getPortfolioId(), portfolioSecurityCreateDTO.getSecurityId())
                .ifPresent(existing -> {
                    throw new BusinessException("投资组合中已包含该证券: " + security.getName());
                });

        // 验证购买数量和价格
        if (portfolioSecurityCreateDTO.getQuantity() <= 0) {
            throw new BusinessException("购买数量必须大于0");
        }
        if (portfolioSecurityCreateDTO.getPurchasePrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("出售价格必须大于0");
        }

        // 创建投资组合证券记录
        PortfolioSecurity portfolioSecurity = new PortfolioSecurity();
        portfolioSecurity.setPortfolio(portfolio);
        portfolioSecurity.setSecurity(security);
        portfolioSecurity.setQuantity(portfolioSecurityCreateDTO.getQuantity());
        portfolioSecurity.setPurchaseDate(portfolioSecurityCreateDTO.getPurchaseDate());
        portfolioSecurity.setPurchasePrice(portfolioSecurityCreateDTO.getPurchasePrice());

        PortfolioSecurity saved = portfolioSecurityRepository.save(portfolioSecurity);

        // 更新投资组合总价值
        updatePortfolioTotalValue(portfolio.getId());

        return convertToDTO(saved);
    }

    // 从投资组合删除证券
    @Override
    public void removeSecurityFromPortfolio(Long portfolioId, Long securityId) {
        // 验证投资组合是否存在
        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new ResourceNotFoundException("投资组合不存在，ID: " + portfolioId));

        // 验证证券是否存在
        Security security = securityRepository.findById(securityId)
                .orElseThrow(() -> new ResourceNotFoundException("证券不存在，ID: " + securityId));

        // 检查投资组合中是否包含该证券
        PortfolioSecurity existing = portfolioSecurityRepository
                .findByPortfolioIdAndSecurityId(portfolioId, securityId)
                .orElseThrow(() -> new BusinessException("投资组合中不包含该证券: " + security.getName()));

        // 删除证券记录
        portfolioSecurityRepository.delete(existing);

        // 更新投资组合总价值
        updatePortfolioTotalValue(portfolioId);
    }

    // 更新投资组合
    @Override
    public PortfolioSecurityDTO updatePortfolioSecurityId(Long id, PortfolioSecurityCreateDTO portfolioSecurityCreateDTO) {

        // 验证投资组合是否存在
        Portfolio portfolio = portfolioRepository.findById(portfolioSecurityCreateDTO.getPortfolioId())
                .orElseThrow(() -> new ResourceNotFoundException("投资组合不存在，ID: " + portfolioSecurityCreateDTO.getPortfolioId()));

        // 验证证券是否存在
        Security security = securityRepository.findById(portfolioSecurityCreateDTO.getSecurityId())
                .orElseThrow(() -> new ResourceNotFoundException("证券不存在，ID: " + portfolioSecurityCreateDTO.getSecurityId()));

        PortfolioSecurity portfolioSecurity = portfolioSecurityRepository.findByPortfolioIdAndSecurityId(portfolioSecurityCreateDTO.getPortfolioId(), portfolioSecurityCreateDTO.getSecurityId())
                .orElseThrow(() -> new ResourceNotFoundException("投资组合证券记录不存在，ID: " + id));

        // 验证购买数量和价格
        if (portfolioSecurityCreateDTO.getQuantity() <= 0) {
            throw new BusinessException("购买数量必须大于0");
        }
        if (portfolioSecurityCreateDTO.getPurchasePrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("购买价格必须大于0");
        }

        // 更新字段
        portfolioSecurity.setPortfolio(portfolio);
        portfolioSecurity.setSecurity(security);
        portfolioSecurity.setQuantity(portfolioSecurityCreateDTO.getQuantity());
        portfolioSecurity.setPurchaseDate(portfolioSecurityCreateDTO.getPurchaseDate());
        portfolioSecurity.setPurchasePrice(portfolioSecurityCreateDTO.getPurchasePrice());

        PortfolioSecurity updated = portfolioSecurityRepository.save(portfolioSecurity);

        // 更新投资组合总价值
        updatePortfolioTotalValue(portfolio.getId());

        return convertToDTO(updated);
    }


    // 获取指定投资组合ID下的所有证券信息
    @Override
    public List<PortfolioSecurityDTO> getSecuritiesByPortfolioId(Long portfolioId) {
        // 验证投资组合是否存在
        if (!portfolioRepository.existsById(portfolioId)) {
            throw new ResourceNotFoundException("投资组合不存在，ID: " + portfolioId);
        }

        return portfolioSecurityRepository.findByPortfolioId(portfolioId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // 获取包含指定证券的所有投资组合信息
    public List<PortfolioSecurityDTO> getPortfoliosBySecurityId(Long securityId) {
        // 验证证券是否存在
        if (!securityRepository.existsById(securityId)) {
            throw new ResourceNotFoundException("证券不存在，ID: " + securityId);
        }

        return portfolioSecurityRepository.findBySecurityId(securityId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    // 在现有的投资组合中购买更多证券
    public PortfolioSecurityDTO buyMoreSecurities(Long portfolioId, Long securityId, int quantity, BigDecimal price) {
        // 验证投资组合是否存在
        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new ResourceNotFoundException("投资组合不存在，ID: " + portfolioId));

        // 验证证券是否存在
        Security security = securityRepository.findById(securityId)
                .orElseThrow(() -> new ResourceNotFoundException("证券不存在，ID: " + securityId));

        // 验证购买数量和价格
        if (quantity <= 0) {
            throw new BusinessException("购买数量必须大于0");
        }
        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("购买价格必须大于0");
        }

        // 检查投资组合中是否已包含该证券
        PortfolioSecurity existing = portfolioSecurityRepository
                .findByPortfolioIdAndSecurityId(portfolioId, securityId)
                .map(ps -> {
                    // 如果存在，更新数量+价格
                    ps.setQuantity(ps.getQuantity() + quantity);
                    ps.setPurchasePrice(price);
                    return portfolioSecurityRepository.save(ps);
                })
                .orElseGet(() -> {
                    // 如果不存在，创建新记录
                    PortfolioSecurity newPs = new PortfolioSecurity();
                    newPs.setPortfolio(portfolio);
                    newPs.setSecurity(security);
                    newPs.setQuantity(quantity);
                    newPs.setPurchaseDate(java.time.LocalDate.now());
                    newPs.setPurchasePrice(price);
                    return portfolioSecurityRepository.save(newPs);
                });

        // 更新投资组合总价值
        updatePortfolioTotalValue(portfolioId);

        return convertToDTO(existing);
    }


    public PortfolioSecurityDTO sellSecurities(Long portfolioId, Long securityId, int quantity) {
        // 验证投资组合是否存在
        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new ResourceNotFoundException("投资组合不存在，ID: " + portfolioId));

        // 验证证券是否存在
        Security security = securityRepository.findById(securityId)
                .orElseThrow(() -> new ResourceNotFoundException("证券不存在，ID: " + securityId));

        // 检查投资组合中是否包含该证券
        PortfolioSecurity existing = portfolioSecurityRepository
                .findByPortfolioIdAndSecurityId(portfolioId, securityId)
                .orElseThrow(() -> new BusinessException("投资组合中不存在该证券"
                        + security.getName()));

        // 验证卖出数量
        if (quantity <= 0) {
            throw new BusinessException("卖出数量必须大于0");
        }
        if (quantity > existing.getQuantity()) {
            throw new BusinessException("卖出数量不能超过持有数量");
        }

        if (quantity == existing.getQuantity()) {
            // 如果卖出全部，删除记录
            portfolioSecurityRepository.delete(existing);
        } else {
            // 如果卖出部分，减少数量
            existing.setQuantity(existing.getQuantity() - quantity);
            existing = portfolioSecurityRepository.save(existing);
        }

        // 更新投资组合总价值
        updatePortfolioTotalValue(portfolioId);

        return convertToDTO(existing);
    }

    // 更新投资组合总价值
    private void updatePortfolioTotalValue(Long portfolioId) {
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
    }

    // 转换方法：Entity -> DTO
    private PortfolioSecurityDTO convertToDTO(PortfolioSecurity portfolioSecurity) {
        PortfolioSecurityDTO portfolioSecurityDTO = new PortfolioSecurityDTO();
        portfolioSecurityDTO.setId(portfolioSecurity.getId());
        portfolioSecurityDTO.setPortfolioId(portfolioSecurity.getPortfolio().getId());
        portfolioSecurityDTO.setSecurityId(portfolioSecurity.getSecurity().getId());
        portfolioSecurityDTO.setSecurityName(portfolioSecurity.getSecurity().getName());
        portfolioSecurityDTO.setSecuritySymbol(portfolioSecurity.getSecurity().getSymbol());
        portfolioSecurityDTO.setQuantity(portfolioSecurity.getQuantity());
        portfolioSecurityDTO.setPurchaseDate(portfolioSecurity.getPurchaseDate());
        portfolioSecurityDTO.setPurchasePrice(portfolioSecurity.getPurchasePrice());

        // 计算总价值
        BigDecimal totalValue = portfolioSecurity.getPurchasePrice()
                .multiply(BigDecimal.valueOf(portfolioSecurity.getQuantity()));
        portfolioSecurityDTO.setTotalValue(totalValue);

        return portfolioSecurityDTO;
    }
}
