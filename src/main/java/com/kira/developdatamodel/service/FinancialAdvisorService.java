package com.kira.developdatamodel.service;

import com.kira.developdatamodel.dto.clientdto.ClientDTO;
import com.kira.developdatamodel.dto.financiaadvisorldto.FinancialAdvisorCreateDTO;
import com.kira.developdatamodel.dto.financiaadvisorldto.FinancialAdvisorDTO;
import com.kira.developdatamodel.dto.financiaadvisorldto.FinancialLoginRequestDTO;
import com.kira.developdatamodel.dto.financiaadvisorldto.FinancialLoginResponseDTO;

import java.util.List;

public interface FinancialAdvisorService {

    // 注册财务顾问
    FinancialAdvisorDTO financialRegister(FinancialAdvisorCreateDTO advisorDTO);

    // 财务顾问登录
    FinancialLoginResponseDTO financialLoginResponse(FinancialLoginRequestDTO financialLoginRequestDTO);

    // 获取所有财务顾问
    List<FinancialAdvisorDTO> getAllAdvisors();

    // 根据ID获取财务顾问
    FinancialAdvisorDTO getAdvisorById(Long id);

    // 根据ID更新财务顾问
    FinancialAdvisorDTO updateAdvisor(Long id, FinancialAdvisorCreateDTO advisorDTO);

    // 根据ID删除财务顾问
    void deleteAdvisor(Long id);

    // 获取财务顾问的客户列表
    List<ClientDTO> getAdvisorClients(Long advisorId);
}
