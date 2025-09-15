package com.kira.developdatamodel.dto.securitydto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SecurityDTO {
    private Long id;
    private String name;
    private Integer category; // 类型编码
    private String symbol;
    private String description;
    private String categoryName; // 用于显示分类名称，如"股票"、"债券"等
}
