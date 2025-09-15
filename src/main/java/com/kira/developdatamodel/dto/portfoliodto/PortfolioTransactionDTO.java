package com.kira.developdatamodel.dto.portfoliodto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

// 投资组合交易DTO
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioTransactionDTO {
    private Long id;
    private Long portfolioId;
    private Long securityId;
    private String securityName;
    private String transactionType; // 购买 出售
    private int quantity;
    private BigDecimal price;
    private BigDecimal totalAmount;
    private LocalDate transactionDate;
}
