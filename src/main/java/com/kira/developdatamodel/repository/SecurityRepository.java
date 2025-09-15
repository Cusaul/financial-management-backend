package com.kira.developdatamodel.repository;

import com.kira.developdatamodel.entity.Security;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SecurityRepository extends JpaRepository<Security, Long> {

    Optional<Security> findBySymbol(String symbol);

    List<Security> findByCategory(Integer category);

    boolean existsBySymbol(String symbol);
}
