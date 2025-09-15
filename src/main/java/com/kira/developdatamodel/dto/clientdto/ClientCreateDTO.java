package com.kira.developdatamodel.dto.clientdto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientCreateDTO {
    private String name;
    private String password;
    private String email;
    private String phone;
    private String address;
    private Long financialAdvisorId;
    private String financialAdvisorName;
}
