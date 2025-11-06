package br.com.jacto.user_service.controller;

import br.com.jacto.user_service.dto.AdminCreateDTO;
import br.com.jacto.user_service.dto.ClientCreateDTO;
import br.com.jacto.user_service.dto.TechnicianCreateDTO;
import br.com.jacto.user_service.model.Admin;
import br.com.jacto.user_service.model.Client;
import br.com.jacto.user_service.model.Technician;
import br.com.jacto.user_service.service.AdminService;
import br.com.jacto.user_service.service.ClientService;
import br.com.jacto.user_service.service.TechnicianService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/admins")
public class AdminController {

    private final AdminService adminService;
    private final TechnicianService technicianService;
    private final ClientService clientService;

    public AdminController(AdminService adminService, TechnicianService technicianService, ClientService clientService) {
        this.adminService = adminService;
        this.technicianService = technicianService;
        this.clientService = clientService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')") // Adicionado para restringir o acesso a admins
    public ResponseEntity<Admin> createAdmin(@RequestBody AdminCreateDTO adminCreateDTO) {
        Admin admin = adminService.createAdmin(adminCreateDTO);
        return new ResponseEntity<>(admin, HttpStatus.CREATED);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')") // Adicionado para restringir o acesso a admins
    public List<Admin> getAllAdmins() {
        return adminService.getAllAdmins();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')") // Adicionado para restringir o acesso a admins
    public ResponseEntity<Admin> getAdminById(@PathVariable UUID id) {
        return adminService.getAdminById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint para admins criarem técnicos manualmente
    @PostMapping("/technicians")
    @PreAuthorize("hasRole('ADMIN')") // Adicionado para restringir o acesso a admins
    public ResponseEntity<Technician> createTechnicianByAdmin(@RequestBody TechnicianCreateDTO technicianCreateDTO) {
        Technician technician = technicianService.createTechnician(technicianCreateDTO, UUID.randomUUID());
        return new ResponseEntity<>(technician, HttpStatus.CREATED);
    }

    // Endpoint para admins criarem clientes manualmente
    @PostMapping("/clients")
    @PreAuthorize("hasRole('ADMIN')") // Adicionado para restringir o acesso a admins
    public ResponseEntity<Client> createClientByAdmin(@RequestBody ClientCreateDTO clientCreateDTO) {
        Client client = new Client();
        client.setFullName(clientCreateDTO.getFullName());
        client.setEmail(clientCreateDTO.getEmail());
        client.setPhoneNumber(clientCreateDTO.getPhoneNumber());
        client.setAddress(clientCreateDTO.getAddress());
        Client createdClient = clientService.createClient(client);
        return new ResponseEntity<>(createdClient, HttpStatus.CREATED);
    }
}
