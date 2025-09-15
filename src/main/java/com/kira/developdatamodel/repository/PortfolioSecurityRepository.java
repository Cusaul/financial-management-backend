package com.kira.developdatamodel.repository;

import com.kira.developdatamodel.entity.PortfolioSecurity;
import com.kira.developdatamodel.entity.PortfolioSecurityPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PortfolioSecurityRepository extends JpaRepository<PortfolioSecurity, PortfolioSecurityPK> {

    List<PortfolioSecurity> findByPortfolioId(Long portfolioId);

    List<PortfolioSecurity> findBySecurityId(Long securityId);

    // 根据给定的投资组合ID和证券ID来查询特定的投资组合中的特定证券
    Optional<PortfolioSecurity> findByPortfolioIdAndSecurityId(Long portfolioId, Long securityId);

    void deleteByPortfolioId(Long portfolioId);


}
