package com.kira.developdatamodel.dto.portfoliodto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioCreateDTO {
    private String name;
    private Long clientId;
}
