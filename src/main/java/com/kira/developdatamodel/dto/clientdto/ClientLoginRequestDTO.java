package com.kira.developdatamodel.dto.clientdto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientLoginRequestDTO {
    private String username; // 可以是邮箱或手机号
    private String password;
}
