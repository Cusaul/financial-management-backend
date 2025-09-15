package com.kira.developdatamodel.dto.financiaadvisorldto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancialAdvisorDTO {
    private Long id;
    private String name;
    private String department;
    private String email;
    private String phone;
}



