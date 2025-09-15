package com.kira.developdatamodel.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "security")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Security {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private Integer category; // 1=Stock, 2=Bond, 3=Mutual Fund, etc.

    @Column(nullable = false, unique = true, length = 20)
    private String symbol;

    @Column(length = 255)
    private String description;

    @Column(name = "categoryName", length = 255)
    private String categoryName;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // 一对多关系：一种证券可以在多个投资组合中
    @OneToMany(mappedBy = "security", cascade = CascadeType.ALL) // security属性是关系的拥有者，即PortfolioSecurity知道它属于哪个security
    private List<PortfolioSecurity> portfolioSecurities;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Security(String name, String symbol, Integer category, String description) {
        this.name = name;
        this.symbol = symbol;
        this.category = category;
        this.description = description;
    }
}
