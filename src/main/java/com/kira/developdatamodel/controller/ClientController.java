package com.kira.developdatamodel.controller;

import com.kira.developdatamodel.dto.ResponseDTO;
import com.kira.developdatamodel.dto.clientdto.ClientCreateDTO;
import com.kira.developdatamodel.dto.clientdto.ClientDTO;
import com.kira.developdatamodel.dto.clientdto.ClientLoginRequestDTO;
import com.kira.developdatamodel.dto.clientdto.ClientLoginResponseDTO;
import com.kira.developdatamodel.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController extends BaseController {

    private final ClientService clientService;

    @PostMapping("/register")
    public ResponseEntity<ResponseDTO<ClientDTO>> registerClient(@RequestBody ClientCreateDTO clientDTO) {
        ClientDTO createdClient = clientService.registerClient(clientDTO);
        return created(createdClient);
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseDTO<ClientLoginResponseDTO>> loginClient(@RequestBody ClientLoginRequestDTO LoginRequestDTO) {
        ClientLoginResponseDTO loginResponse = clientService.clientLoginResponseDTO(LoginRequestDTO);
        return success(loginResponse);
    }

    @GetMapping("all-clients")
    public ResponseEntity<ResponseDTO<List<ClientDTO>>> getAllClients() {
        List<ClientDTO> clients = clientService.getAllClients();
        return success(clients);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO<ClientDTO>> getClientById(@PathVariable Long id) {
        ClientDTO client = clientService.getClientById(id);
        return success(client);
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<ResponseDTO<ClientDTO>> getClientByPhone(@PathVariable String phone) {
        ClientDTO client = clientService.getClientByPhone(phone);
        return success(client);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO<ClientDTO>> updateClient(
            @PathVariable Long id,
            @RequestBody ClientCreateDTO clientDTO) {
        ClientDTO updatedClient = clientService.updateClient(id, clientDTO);
        return success("更新成功", updatedClient);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO<Void>> deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
        return success(null);
    }

    @GetMapping("/advisor/{advisorId}")
    public ResponseEntity<ResponseDTO<List<ClientDTO>>> getClientsByAdvisorId(@PathVariable Long advisorId) {
        List<ClientDTO> clients = clientService.getClientsByAdvisorId(advisorId);
        return success(clients);
    }
}
