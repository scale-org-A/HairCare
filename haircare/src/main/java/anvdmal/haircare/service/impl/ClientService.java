package anvdmal.haircare.service.impl;

import anvdmal.haircare.entity.Client;
import anvdmal.haircare.repository.impl.ClientRepository;
import anvdmal.haircare.service.IClientService;
import anvdmal.haircare.api.dto.*;
import anvdmal.haircare.api.exception.AlreadyExistsException;
import anvdmal.haircare.api.exception.InvalidCredentialsException;
import anvdmal.haircare.api.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ClientService implements IClientService {
    private ClientRepository clientRepository;
    private final ConcurrentHashMap<String, Boolean> sessions = new ConcurrentHashMap<>();

    @Override
    public ClientResponse getClientById(UUID id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));
        return new ClientResponse(client.getId(), client.getName(), client.getEmail());
    }

    @Override
    public RegisterResponse register(RegisterRequest request) {
        if (clientRepository.existsByEmail(request.email())) {
            throw new AlreadyExistsException("Client", "not unique email");
        }

        Client newClient = toEntity(request);
        clientRepository.create(newClient);

        return new RegisterResponse(newClient.getId(), newClient.getName(), newClient.getEmail());
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Client client = clientRepository.findByEmail(request.email())
                .orElseThrow(() -> new ResourceNotFoundException("Client"));

        if (!client.getPassword().equals(request.password())) {
            throw new InvalidCredentialsException("Invalid password");
        }

        sessions.put(client.getEmail(), true);
        return new LoginResponse("Login successful! Hi, " + client.getName());
    }

    @Override
    public void logout(String email) {
        sessions.remove(email);
    }

    @Autowired
    public void setClientRepository(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    private Client toEntity(RegisterRequest request) {
        return new Client(request.email(), request.password(), request.name());
    }
}

