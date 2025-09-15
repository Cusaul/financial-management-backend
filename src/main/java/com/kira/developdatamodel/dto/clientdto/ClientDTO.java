package com.kira.developdatamodel.dto.clientdto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientDTO {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String address;
    private Long financialAdvisorId;
    private String financialAdvisorName;
}
