package com.kira.developdatamodel.service.impl;

import com.kira.developdatamodel.common.constant.SecurityEnum;
import com.kira.developdatamodel.dto.securitydto.SecurityCreateDTO;
import com.kira.developdatamodel.dto.securitydto.SecurityDTO;
import com.kira.developdatamodel.entity.Security;
import com.kira.developdatamodel.exception.DuplicateResourceException;
import com.kira.developdatamodel.exception.ResourceNotFoundException;
import com.kira.developdatamodel.repository.SecurityRepository;
import com.kira.developdatamodel.service.SecurityService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SecurityServiceImpl implements SecurityService {

    private final SecurityRepository securityRepository;

    @Override
    public SecurityDTO createSecurity(SecurityCreateDTO securityDTO) {
        // 检查证券代码是否已存在
        if (securityRepository.existsBySymbol(securityDTO.getSymbol())) {
            throw new DuplicateResourceException("证券代码已存在: " + securityDTO.getSymbol());
        }

        // 创建证券实体
        Security security = new Security();
        security.setName(securityDTO.getName());
        security.setCategory(securityDTO.getCategory());
        security.setSymbol(securityDTO.getSymbol());
        security.setDescription(securityDTO.getDescription());

        Security savedSecurity = securityRepository.save(security);
        return convertToDTO(savedSecurity);
    }

    // 获取所有证券
    @Override
    public List<SecurityDTO> getAllSecurities() {
        return securityRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // 通过id获取特定证券
    @Override
    public SecurityDTO getSecurityById(Long id) {
        Security security = securityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("证券不存在，ID: " + id));
        return convertToDTO(security);
    }

    // 通过代码获取特定证券
    public SecurityDTO getSecurityBySymbol(String symbol) {
        Security security = securityRepository.findBySymbol(symbol)
                .orElseThrow(() -> new ResourceNotFoundException("证券不存在，代码: " + symbol));
        return convertToDTO(security);
    }

    // 获取某一特定类别的证券列表
    @Override
    public List<SecurityDTO> getSecuritiesByCategory(Integer category) {
        return securityRepository.findByCategory(category).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // 更新证券
    @Override
    public SecurityDTO updateSecurity(Long id, SecurityCreateDTO securityDTO) {
        Security security = securityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("证券不存在，ID: " + id));

        // 检查证券代码是否被其他证券使用
        if (!security.getSymbol().equals(securityDTO.getSymbol()) &&
                securityRepository.existsBySymbol(securityDTO.getSymbol())) {
            throw new DuplicateResourceException("证券代码已存在: " + securityDTO.getSymbol());
        }

        // 更新字段
        security.setName(securityDTO.getName());
        security.setCategory(securityDTO.getCategory());
        security.setSymbol(securityDTO.getSymbol());
        security.setDescription(securityDTO.getDescription());

        Security updatedSecurity = securityRepository.save(security);
        return convertToDTO(updatedSecurity);
    }

    // 删除证券
    @Override
    public void deleteSecurity(Long id) {
        if (!securityRepository.existsById(id)) {
            throw new ResourceNotFoundException("证券不存在，ID: " + id);
        }
        securityRepository.deleteById(id);
    }

    // 转换：Entity -> DTO数据传输对象
    private SecurityDTO convertToDTO(Security security) {
        SecurityDTO dto = new SecurityDTO();
        dto.setId(security.getId());
        dto.setName(security.getName());
        dto.setCategory(security.getCategory());
        dto.setSymbol(security.getSymbol());
        dto.setDescription(security.getDescription());
        dto.setCategoryName(getCategoryName(security.getCategoryName()));
        return dto;
    }

    // 获取证券分类名称
    private String getCategoryName(String category) {
        try {
            return SecurityEnum.valueOf(category).getCategory();
        } catch (IllegalArgumentException e) {
            return "未知分类";
        }
    }

    // 验证证券分类是否有效
    private boolean isValidCategory(Integer code) {
        try {
            SecurityEnum.valueOfCode(code);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
