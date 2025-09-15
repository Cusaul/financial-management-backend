package com.kira.developdatamodel.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioSecurityPK implements Serializable {

    @Column(name = "portfolio_id")
    private Long portfolioId;

    @Column(name = "security_id")
    private Long securityId;
}
