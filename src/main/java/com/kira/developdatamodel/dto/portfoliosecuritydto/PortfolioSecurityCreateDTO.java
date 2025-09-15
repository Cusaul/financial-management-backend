package com.kira.developdatamodel.dto.portfoliosecuritydto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioSecurityCreateDTO {
    private Long portfolioId;
    private Long securityId;
    private Integer quantity;
    private LocalDate purchaseDate;
    private BigDecimal purchasePrice;
}
