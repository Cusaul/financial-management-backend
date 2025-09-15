package com.kira.developdatamodel.dto.securitydto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SecurityCreateDTO {
    private String name;
    private Integer category;
    private String symbol;
    private String description;
    private String categoryName;
}
