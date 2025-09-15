package com.kira.developdatamodel.dto.clientdto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientLoginResponseDTO {
    private String token;
    private ClientDTO user;
}
