package com.kira.developdatamodel.repository;

import com.kira.developdatamodel.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findByPhone(String phone);

    boolean existsByPhone(String phone);

    Optional<Client> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Client> findByFinancialAdvisorId(Long financialAdvisorId);


}
