package com.kira.developdatamodel.dto.financiaadvisorldto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancialAdvisorCreateDTO {
    private String name;
    private String department;
    private String email;
    private String phone;
    private String password;
}
