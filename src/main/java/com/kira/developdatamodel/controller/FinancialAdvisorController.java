package com.kira.developdatamodel.controller;

import com.kira.developdatamodel.dto.ResponseDTO;
import com.kira.developdatamodel.dto.clientdto.ClientDTO;
import com.kira.developdatamodel.dto.financiaadvisorldto.FinancialAdvisorCreateDTO;
import com.kira.developdatamodel.dto.financiaadvisorldto.FinancialAdvisorDTO;
import com.kira.developdatamodel.dto.financiaadvisorldto.FinancialLoginRequestDTO;
import com.kira.developdatamodel.dto.financiaadvisorldto.FinancialLoginResponseDTO;
import com.kira.developdatamodel.service.FinancialAdvisorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/financial-advisors")
@RequiredArgsConstructor
public class FinancialAdvisorController extends BaseController {

    private final FinancialAdvisorService financialAdvisorService;

    @PostMapping("/register")
    public ResponseEntity<ResponseDTO<FinancialAdvisorDTO>> registerAdvisor(@RequestBody FinancialAdvisorCreateDTO advisorDTO) {
        FinancialAdvisorDTO createdAdvisor = financialAdvisorService.financialRegister(advisorDTO);
        return created(createdAdvisor);
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseDTO<FinancialLoginResponseDTO>> loginAdvisor(@RequestBody FinancialLoginRequestDTO financialLoginRequestDTO) {
        FinancialLoginResponseDTO loginResponse = financialAdvisorService.financialLoginResponse(financialLoginRequestDTO);
        return success(loginResponse);
    }

    @GetMapping("all-advisors")
    public ResponseEntity<ResponseDTO<List<FinancialAdvisorDTO>>> getAllAdvisors() {
        List<FinancialAdvisorDTO> advisors = financialAdvisorService.getAllAdvisors();
        return success(advisors);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO<FinancialAdvisorDTO>> getAdvisorById(@PathVariable Long id) {
        FinancialAdvisorDTO advisor = financialAdvisorService.getAdvisorById(id);
        return success(advisor);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ResponseDTO<FinancialAdvisorDTO>> getAdvisorByEmail(@PathVariable Long id) {
        FinancialAdvisorDTO advisor = financialAdvisorService.getAdvisorById(id);
        return success(advisor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO<FinancialAdvisorDTO>> updateAdvisor(
            @PathVariable Long id,
            @RequestBody FinancialAdvisorCreateDTO advisorDTO) {
        FinancialAdvisorDTO updatedAdvisor = financialAdvisorService.updateAdvisor(id, advisorDTO);
        return success("更新成功", updatedAdvisor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO<Void>> deleteAdvisor(@PathVariable Long id) {
        financialAdvisorService.deleteAdvisor(id);
        return success(null);
    }

    @GetMapping("/{id}/clients")
    public ResponseEntity<ResponseDTO<List<ClientDTO>>> getAdvisorClients(@PathVariable Long id) {
        List<ClientDTO> clients = financialAdvisorService.getAdvisorClients(id);
        return success(clients);
    }
}
