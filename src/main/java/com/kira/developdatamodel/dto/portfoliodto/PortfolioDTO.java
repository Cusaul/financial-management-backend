package com.kira.developdatamodel.dto.portfoliodto;

import com.kira.developdatamodel.dto.portfoliosecuritydto.PortfolioSecurityDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioDTO {
    private Long id;
    private String name;
    private BigDecimal totalValue;
    private LocalDate creationDate;
    private Long clientId;
    private String clientName;
    private Long financeAdvisorId;
    private String financeAdvisorName;
    private List<PortfolioSecurityDTO> securities;
}
