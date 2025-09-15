package com.kira.developdatamodel.service;

import com.kira.developdatamodel.dto.clientdto.ClientCreateDTO;
import com.kira.developdatamodel.dto.clientdto.ClientDTO;
import com.kira.developdatamodel.dto.clientdto.ClientLoginRequestDTO;
import com.kira.developdatamodel.dto.clientdto.ClientLoginResponseDTO;

import java.util.List;

public interface ClientService {

    // 注册客户
    ClientDTO registerClient(ClientCreateDTO clientDTO);

    // 客户登录
    ClientLoginResponseDTO clientLoginResponseDTO(ClientLoginRequestDTO clientLoginRequestDTO);

    // 获取所有客户
    List<ClientDTO> getAllClients();

    // 根据ID获取客户
    ClientDTO getClientById(Long id);

    // 根据电话获取客户
    ClientDTO getClientByPhone(String phone);

    // 根据ID更新客户
    ClientDTO updateClient(Long id, ClientCreateDTO clientDTO);

    // 根据ID删除客户
    void deleteClient(Long id);

    // 根据财务顾问ID获取客户
    List<ClientDTO> getClientsByAdvisorId(Long advisorId);
}
