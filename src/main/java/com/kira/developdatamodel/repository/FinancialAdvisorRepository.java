package com.kira.developdatamodel.repository;

import com.kira.developdatamodel.entity.FinancialAdvisor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * 数据访问层
 * 使用 Spring Data JPA 的 Repository 接口
 */

@Repository
public interface FinancialAdvisorRepository extends JpaRepository<FinancialAdvisor, Long> {

    Optional<FinancialAdvisor> findByPhone(String phone);
    Optional<FinancialAdvisor> findByEmail(String email);

    boolean existsByPhone(String phone);
    boolean existsByEmail(String email);
}
