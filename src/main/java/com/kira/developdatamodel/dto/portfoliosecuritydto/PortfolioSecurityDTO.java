package com.kira.developdatamodel.dto.portfoliosecuritydto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioSecurityDTO {
    private Long id;
    private Long portfolioId;
    private Long securityId;
    private String securityName;
    private String securitySymbol;
    private Integer category;
    private Integer quantity;
    private LocalDate purchaseDate;
    private BigDecimal purchasePrice;
    private BigDecimal totalValue; // 数量 * 购买价格
}
