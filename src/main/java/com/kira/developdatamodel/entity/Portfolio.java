package com.kira.developdatamodel.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "portfolio")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "riskLevel")
    private int riskLevel;

    @Column(name = "total_value", precision = 15, scale = 2)
    private BigDecimal totalValue = BigDecimal.ZERO;

    @Column(name = "creation_date")
    private LocalDate creationDate;

    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;

    // 一对一关系：一个投资组合属于一个客户
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false, unique = true)
    private Client client;

    // 一对多关系：一个投资组合包含多个证券
    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, orphanRemoval = true) // portfolio属性是关系的拥有者，即PortfolioSecurity知道它属于哪个Portfolio
    private List<PortfolioSecurity> portfolioSecurities;

    @PrePersist
    protected void onCreate() {
        creationDate = LocalDate.now();
        lastUpdated = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        lastUpdated = LocalDateTime.now();
    }
}
