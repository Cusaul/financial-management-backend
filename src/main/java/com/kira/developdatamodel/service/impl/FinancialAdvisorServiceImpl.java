package com.kira.developdatamodel.service.impl;

import com.kira.developdatamodel.dto.clientdto.ClientDTO;
import com.kira.developdatamodel.dto.financiaadvisorldto.FinancialAdvisorCreateDTO;
import com.kira.developdatamodel.dto.financiaadvisorldto.FinancialAdvisorDTO;
import com.kira.developdatamodel.dto.financiaadvisorldto.FinancialLoginRequestDTO;
import com.kira.developdatamodel.dto.financiaadvisorldto.FinancialLoginResponseDTO;
import com.kira.developdatamodel.entity.FinancialAdvisor;
import com.kira.developdatamodel.exception.DuplicateResourceException;
import com.kira.developdatamodel.exception.ResourceNotFoundException;
import com.kira.developdatamodel.repository.FinancialAdvisorRepository;
import com.kira.developdatamodel.service.FinancialAdvisorService;
import com.kira.developdatamodel.util.JwtUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class FinancialAdvisorServiceImpl implements FinancialAdvisorService {

    private final FinancialAdvisorRepository financialAdvisorRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Override
    public FinancialAdvisorDTO financialRegister(FinancialAdvisorCreateDTO advisorDTO) {
        // 检查手机号是否已存在
        if (financialAdvisorRepository.existsByPhone(advisorDTO.getPhone())) {
            throw new DuplicateResourceException("手机号已被注册");
        }

        // 检查邮箱是否已存在（修复这里的错误，之前用的是existsByPhone）
        if (financialAdvisorRepository.existsByEmail(advisorDTO.getEmail())) {
            throw new DuplicateResourceException("邮箱已被注册");
        }

        // 创建财务顾问实体
        FinancialAdvisor advisor = new FinancialAdvisor();
        advisor.setName(advisorDTO.getName());
        advisor.setDepartment(advisorDTO.getDepartment());
        advisor.setEmail(advisorDTO.getEmail());
        advisor.setPhone(advisorDTO.getPhone());
        advisor.setPassword(passwordEncoder.encode(advisorDTO.getPassword()));

        // 保存到数据库
        FinancialAdvisor savedAdvisor = financialAdvisorRepository.save(advisor);

        // 转换为DTO并返回
        return convertToDTO(savedAdvisor);
    }

    public FinancialLoginResponseDTO financialLoginResponse(FinancialLoginRequestDTO loginRequestDTO) {
        String username = loginRequestDTO.getUsername();

        // 认证用户
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, loginRequestDTO.getPassword())
        );

        // 设置认证信息到上下文
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 获取用户信息（修复loginDTO引用错误）
        FinancialAdvisor advisor;
        if (username.contains("@")) {
            // 如果是邮箱登录
            advisor = financialAdvisorRepository.findByEmail(username)
                    .orElseThrow(() -> new ResourceNotFoundException("财务顾问不存在"));
        } else {
            // 如果是手机号登录
            advisor = financialAdvisorRepository.findByPhone(username)
                    .orElseThrow(() -> new ResourceNotFoundException("财务顾问不存在"));
        }

        // 生成JWT令牌
        JwtUtil jwtUtil = new JwtUtil();
        String token = jwtUtil.generateToken(advisor.getId());

        // 返回正确的响应DTO类型
        return new FinancialLoginResponseDTO(token, convertToDTO(advisor));
    }

    @Override
    public List<FinancialAdvisorDTO> getAllAdvisors() {
        return financialAdvisorRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public FinancialAdvisorDTO getAdvisorById(Long id) {
        FinancialAdvisor advisor = financialAdvisorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("财务顾问不存在，ID: " + id));
        return convertToDTO(advisor);
    }

    @Override
    public FinancialAdvisorDTO updateAdvisor(Long id, FinancialAdvisorCreateDTO advisorDTO) {
        FinancialAdvisor advisor = financialAdvisorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("财务顾问不存在，ID: " + id));

        // 检查手机号是否被其他用户使用
        if (!advisor.getPhone().equals(advisorDTO.getPhone()) &&
                financialAdvisorRepository.existsByPhone(advisorDTO.getPhone())) {
            throw new DuplicateResourceException("手机号已被注册");
        }

        // 检查邮箱是否被其他用户使用
        if (!advisor.getEmail().equals(advisorDTO.getEmail()) &&
                financialAdvisorRepository.existsByEmail(advisorDTO.getEmail())) {
            throw new DuplicateResourceException("邮箱已被注册");
        }

        // 更新字段
        advisor.setName(advisorDTO.getName());
        advisor.setDepartment(advisorDTO.getDepartment());
        advisor.setEmail(advisorDTO.getEmail());
        advisor.setPhone(advisorDTO.getPhone());
        if (advisorDTO.getPassword() != null && !advisorDTO.getPassword().isEmpty()) {
            advisor.setPassword(passwordEncoder.encode(advisorDTO.getPassword()));
        }

        FinancialAdvisor updatedAdvisor = financialAdvisorRepository.save(advisor);
        return convertToDTO(updatedAdvisor);
    }

    @Override
    public void deleteAdvisor(Long id) {
        if (!financialAdvisorRepository.existsById(id)) {
            throw new ResourceNotFoundException("财务顾问不存在，ID: " + id);
        }
        financialAdvisorRepository.deleteById(id);
    }

    @Override
    public List<ClientDTO> getAdvisorClients(Long advisorId) {
        // 这里需要注入ClientService，暂时留空
        return null;
    }

    // 转换方法：Entity -> DTO
    private FinancialAdvisorDTO convertToDTO(FinancialAdvisor advisor) {
        FinancialAdvisorDTO dto = new FinancialAdvisorDTO();
        dto.setId(advisor.getId());
        dto.setName(advisor.getName());
        dto.setDepartment(advisor.getDepartment());
        dto.setEmail(advisor.getEmail());
        dto.setPhone(advisor.getPhone());
        return dto;
    }
}
