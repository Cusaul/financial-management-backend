package com.kira.developdatamodel.service.impl;

import com.kira.developdatamodel.dto.clientdto.ClientCreateDTO;
import com.kira.developdatamodel.dto.clientdto.ClientDTO;
import com.kira.developdatamodel.dto.clientdto.ClientLoginRequestDTO;
import com.kira.developdatamodel.dto.clientdto.ClientLoginResponseDTO;
import com.kira.developdatamodel.entity.Client;
import com.kira.developdatamodel.entity.FinancialAdvisor;
import com.kira.developdatamodel.entity.Portfolio;
import com.kira.developdatamodel.exception.DuplicateResourceException;
import com.kira.developdatamodel.exception.ResourceNotFoundException;
import com.kira.developdatamodel.repository.ClientRepository;
import com.kira.developdatamodel.repository.FinancialAdvisorRepository;
import com.kira.developdatamodel.repository.PortfolioRepository;
import com.kira.developdatamodel.service.ClientService;
import com.kira.developdatamodel.util.JwtUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Accessors(chain = true)
@RequiredArgsConstructor
@Transactional
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final FinancialAdvisorRepository financialAdvisorRepository;
    private final PortfolioRepository portfolioRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Override
    public ClientDTO registerClient(ClientCreateDTO clientDTO) {
        // 检查手机号是否存在
        if (clientRepository.existsByPhone(clientDTO.getPhone())) {
            throw new DuplicateResourceException("手机号已被注册");
        }

        // 检查邮箱是否已存在
        if (clientRepository.existsByEmail(clientDTO.getEmail())) {
            throw new DuplicateResourceException("邮箱已被注册");
        }

        // 检查财务顾问是否存在
        FinancialAdvisor advisor = financialAdvisorRepository.findById(clientDTO.getFinancialAdvisorId())
                .orElseThrow(() -> new ResourceNotFoundException("财务顾问不存在，ID: " + clientDTO.getFinancialAdvisorId()));

        // 创建客户实体
        Client client = new Client();
        client.setName(clientDTO.getName());
        client.setPassword(passwordEncoder.encode(clientDTO.getPassword()));
        client.setPhone(clientDTO.getPhone());
        client.setEmail(clientDTO.getEmail());
        client.setAddress(clientDTO.getAddress());
        client.setFinancialAdvisor(advisor);

        // 简单设置密码在DTO中传递，实际项目中应该单独处理
        if (clientDTO.getPassword() != null && !clientDTO.getPassword().isEmpty()) {
            client.setPassword(passwordEncoder.encode(clientDTO.getPassword()));
        }

        // 保存客户
        Client savedClient = clientRepository.save(client);

        // 为客户创建默认投资组合
        Portfolio portfolio = new Portfolio();
        portfolio.setName(savedClient.getName() + "的投资组合");
        portfolio.setClient(savedClient);
        portfolioRepository.save(portfolio);

        return convertToDTO(savedClient);
    }


    public ClientLoginResponseDTO clientLoginResponseDTO(ClientLoginRequestDTO clientLoginRequestDTO) {
        String username = clientLoginRequestDTO.getUsername();
        // 认证用户
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username,  clientLoginRequestDTO.getPassword())
        );

        // 设置认证信息到上下文
        SecurityContextHolder.getContext().setAuthentication(authentication);

        Client client;
        if (username.contains("@")) {
            // 如果是邮箱登录
            client = clientRepository.findByEmail(username)
                    .orElseThrow(() -> new ResourceNotFoundException("客户不存在"));
        } else {
            // 如果是手机号登录
            client = clientRepository.findByPhone(username)
                    .orElseThrow(() -> new ResourceNotFoundException("客户不存在"));
        }

        // 生成JWT令牌
        JwtUtil jwtUtil = new JwtUtil();
        String token = jwtUtil.generateToken(client.getId());

        // 返回正确的响应DTO类型
        return new ClientLoginResponseDTO(token, convertToDTO(client));
    }

    @Override
    public List<ClientDTO> getAllClients() {
        return clientRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ClientDTO getClientById(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("客户不存在，ID: " + id));
        return convertToDTO(client);
    }

    @Override
    public ClientDTO getClientByPhone(String phone) {
        Client client = clientRepository.findByEmail(phone)
                .orElseThrow(() -> new ResourceNotFoundException("客户不存在，邮箱: " + phone));
        return convertToDTO(client);
    }

    @Override
    public ClientDTO updateClient(Long id, ClientCreateDTO clientDTO) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("客户不存在，ID: " + id));

        // 检查手机号是否被其他用户使用
        if (!client.getPhone().equals(clientDTO.getPhone()) &&
                clientRepository.existsByPhone(clientDTO.getPhone())) {
            throw new DuplicateResourceException("手机号已被注册");
        }

        // 检查邮箱是否被其他用户使用
        if (!client.getEmail().equals(clientDTO.getEmail()) &&
                clientRepository.existsByEmail(clientDTO.getEmail())) {
            throw new DuplicateResourceException("邮箱已被注册");
        }

        // 检查财务顾问是否存在
        FinancialAdvisor advisor = financialAdvisorRepository.findById(clientDTO.getFinancialAdvisorId())
                .orElseThrow(() -> new ResourceNotFoundException("财务顾问不存在，ID: " + clientDTO.getFinancialAdvisorId()));

        // 更新字段
        client.setName(clientDTO.getName());
        client.setEmail(clientDTO.getEmail());
        client.setPhone(clientDTO.getPhone());
        client.setAddress(clientDTO.getAddress());
        client.setFinancialAdvisor(advisor);
        if (clientDTO.getPassword() != null && !clientDTO.getPassword().isEmpty()) {
            client.setPassword(passwordEncoder.encode(clientDTO.getPassword()));
        }

        Client updatedClient = clientRepository.save(client);
        return convertToDTO(updatedClient);
    }

    @Override
    public void deleteClient(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new ResourceNotFoundException("客户不存在，ID: " + id);
        }
        clientRepository.deleteById(id);
    }

    @Override
    public List<ClientDTO> getClientsByAdvisorId(Long advisorId) {
        return clientRepository.findByFinancialAdvisorId(advisorId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // 转换方法：Entity -> DTO
    private ClientDTO convertToDTO(Client client) {
        ClientDTO dto = new ClientDTO();
        dto.setId(client.getId());
        dto.setName(client.getName());
        dto.setEmail(client.getEmail());
        dto.setPhone(client.getPhone());
        dto.setAddress(client.getAddress());
        dto.setFinancialAdvisorId(client.getFinancialAdvisor().getId());
        dto.setFinancialAdvisorName(client.getFinancialAdvisor().getName());
        return dto;
    }

    // 转换方法：Entity -> 登录响应DTO
    private ClientDTO convertToClientDTO(Client client) {
        return convertToDTO(client);
    }
}
