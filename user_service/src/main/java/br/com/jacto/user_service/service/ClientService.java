package br.com.jacto.user_service.service;

import br.com.jacto.user_service.model.Client;
import br.com.jacto.user_service.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ClientService {
    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Optional<Client> getClientById(UUID id) {
        return clientRepository.findById(id);
    }

    public Client createClient(Client client) {
        return clientRepository.save(client);
    }

    public Optional<Client> updateClient(UUID id, Client clientDetails) {
        return clientRepository.findById(id).map(client -> {
            client.setFullName(clientDetails.getFullName());
            client.setEmail(clientDetails.getEmail());
            client.setPhoneNumber(clientDetails.getPhoneNumber());
            client.setAddress(clientDetails.getAddress());
            return clientRepository.save(client);
        });
    }

    public void deleteClient(UUID id) {
        clientRepository.deleteById(id);
    }
}
