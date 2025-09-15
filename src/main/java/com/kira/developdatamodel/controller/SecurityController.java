package com.kira.developdatamodel.controller;

import com.kira.developdatamodel.dto.ResponseDTO;
import com.kira.developdatamodel.dto.securitydto.SecurityCreateDTO;
import com.kira.developdatamodel.dto.securitydto.SecurityDTO;
import com.kira.developdatamodel.service.SecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/securities")
@RequiredArgsConstructor
public class SecurityController extends BaseController {

    private final SecurityService securityService;

    @PostMapping
    public ResponseEntity<ResponseDTO<SecurityDTO>> createSecurity(@RequestBody SecurityCreateDTO securityDTO) {
        SecurityDTO createdSecurity = securityService.createSecurity(securityDTO);
        return created(createdSecurity);
    }

    @GetMapping
    public ResponseEntity<ResponseDTO<List<SecurityDTO>>> getAllSecurities() {
        List<SecurityDTO> securities = securityService.getAllSecurities();
        return success(securities);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO<SecurityDTO>> getSecurityById(@PathVariable Long id) {
        SecurityDTO security = securityService.getSecurityById(id);
        return success(security);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ResponseDTO<List<SecurityDTO>>> getSecuritiesByCategory(@PathVariable Integer category) {
        List<SecurityDTO> securities = securityService.getSecuritiesByCategory(category);
        return success(securities);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO<SecurityDTO>> updateSecurity(
            @PathVariable Long id,
            @RequestBody SecurityCreateDTO securityDTO) {
        SecurityDTO updatedSecurity = securityService.updateSecurity(id, securityDTO);
        return success("更新成功", updatedSecurity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO<Void>> deleteSecurity(@PathVariable Long id) {
        securityService.deleteSecurity(id);
        return success(null);
    }
}
