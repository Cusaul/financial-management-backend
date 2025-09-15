package com.kira.developdatamodel.dto.financiaadvisorldto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// 登录请求DTO
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancialLoginRequestDTO {
    private String username; // 可以是邮箱或手机号
    private String password;
}
