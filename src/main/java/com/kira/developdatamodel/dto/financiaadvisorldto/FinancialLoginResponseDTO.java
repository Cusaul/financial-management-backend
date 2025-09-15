package com.kira.developdatamodel.dto.financiaadvisorldto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancialLoginResponseDTO {
    private String token;
    private FinancialAdvisorDTO user;
}
