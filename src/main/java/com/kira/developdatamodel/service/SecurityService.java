package com.kira.developdatamodel.service;

import com.kira.developdatamodel.dto.securitydto.SecurityCreateDTO;
import com.kira.developdatamodel.dto.securitydto.SecurityDTO;

import java.util.List;

public interface SecurityService {

    // 创建证券
    SecurityDTO createSecurity(SecurityCreateDTO securityDTO);

    // 获取所有证券
    List<SecurityDTO> getAllSecurities();

    // 根据ID获取证券
    SecurityDTO getSecurityById(Long id);

    // 根据分类获取证券
    List<SecurityDTO> getSecuritiesByCategory(Integer category);

    // 根据ID更新证券
    SecurityDTO updateSecurity(Long id, SecurityCreateDTO securityDTO);

    // 根据ID删除证券
    void deleteSecurity(Long id);
}
