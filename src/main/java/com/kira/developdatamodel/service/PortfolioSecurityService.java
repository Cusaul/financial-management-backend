package com.kira.developdatamodel.service;

import com.kira.developdatamodel.dto.portfoliosecuritydto.PortfolioSecurityCreateDTO;
import com.kira.developdatamodel.dto.portfoliosecuritydto.PortfolioSecurityDTO;

import java.math.BigDecimal;
import java.util.List;

public interface PortfolioSecurityService {

    // 添加证券到投资组合
    PortfolioSecurityDTO addSecurityToPortfolio(PortfolioSecurityCreateDTO dto);

    // 从投资组合中移除证券
    void removeSecurityFromPortfolio(Long portfolioId, Long securityId);

    // 更新投资组合中的证券
    PortfolioSecurityDTO updatePortfolioSecurityId(Long securityId, PortfolioSecurityCreateDTO dto);

    // 获取投资组合中的所有证券
    List<PortfolioSecurityDTO> getSecuritiesByPortfolioId(Long securityId);

    // 追加购买证券
    PortfolioSecurityDTO buyMoreSecurities(Long portfolioId, Long securityId, int quantity, BigDecimal price);

    // 卖出证券
    PortfolioSecurityDTO sellSecurities(Long portfolioId, Long securityId, int quantity);

}
