package br.com.jacto.user_service.events;

import br.com.jacto.common.events.UserCreatedEvent;
import br.com.jacto.common.util.TraceIdContext;
import br.com.jacto.user_service.dto.ClientCreateDTO;
import br.com.jacto.user_service.dto.AdminCreateDTO;
import br.com.jacto.user_service.dto.TechnicianCreateDTO;
import br.com.jacto.user_service.model.Admin;
import br.com.jacto.user_service.model.Client;
import br.com.jacto.user_service.service.AdminService;
import br.com.jacto.user_service.service.ClientService;
import br.com.jacto.user_service.service.TechnicianService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserEventListener {

    private final TechnicianService technicianService;
    private final ClientService clientService;
    private final AdminService adminService; // Inject AdminService

    @KafkaListener(topics = "${app.kafka.topic.user-created}", groupId = "user-service-group")
    public void handleUserCreatedEvent(UserCreatedEvent event) {
        TraceIdContext.setTraceId(event.getTraceId()); // Set traceId from event to MDC
        try {
            log.info("Received user created event for user ID: {}", event.getUserId());

            if ("TECHNICIAN".equals(event.getUserType())) {
                TechnicianCreateDTO technicianCreateDTO = new TechnicianCreateDTO();
                technicianCreateDTO.setFullName(event.getUsername());
                technicianCreateDTO.setEmail(event.getEmail()); // Use email from event
                technicianCreateDTO.setPhoneNumber(null);
                technicianCreateDTO.setAddress(null);

                technicianService.createTechnician(technicianCreateDTO, event.getUserId());
                log.info("Technician created for user ID: {}", event.getUserId());
            } else if ("CLIENT".equals(event.getUserType())) {
                ClientCreateDTO clientCreateDTO = new ClientCreateDTO();
                clientCreateDTO.setFullName(event.getUsername());
                clientCreateDTO.setEmail(event.getEmail()); // Use email from event
                clientCreateDTO.setPhoneNumber(null);
                clientCreateDTO.setAddress(null);

                Client client = new Client();
                client.setAuthServiceId(event.getUserId()); // Assuming Client model has authServiceId
                client.setFullName(clientCreateDTO.getFullName());
                client.setEmail(clientCreateDTO.getEmail());
                client.setPhoneNumber(clientCreateDTO.getPhoneNumber());
                client.setAddress(clientCreateDTO.getAddress());

                clientService.createClient(client);
                log.info("Client created for user ID: {}", event.getUserId());
            } else if ("ADMIN".equals(event.getUserType())) { // Handle ADMIN user type
                AdminCreateDTO adminCreateDTO = new AdminCreateDTO();
                adminCreateDTO.setFullName(event.getUsername());
                adminCreateDTO.setEmail(event.getEmail());
                adminCreateDTO.setPhoneNumber(null);
                adminCreateDTO.setAddress(null);

                Admin admin = new Admin(event.getUserId(), adminCreateDTO.getFullName(), adminCreateDTO.getEmail());
                admin.setPhoneNumber(adminCreateDTO.getPhoneNumber());
                admin.setAddress(adminCreateDTO.getAddress());

                adminService.createAdmin(admin);
                log.info("Admin created for user ID: {}", event.getUserId());
            } else {
                log.warn("Unknown user type received: {}", event.getUserType());
            }
        } finally {
            TraceIdContext.clearTraceId(); // Clear traceId from MDC
        }
    }
}
