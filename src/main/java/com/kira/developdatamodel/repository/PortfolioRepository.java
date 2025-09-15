package com.kira.developdatamodel.repository;

import com.kira.developdatamodel.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {

    Optional<Portfolio> findByClientId(Long clientId);

    Optional<Portfolio> findByClientPhone(String clientPhone);

}
