package anvdmal.haircare.controller;

import anvdmal.haircare.service.IClientService;
import anvdmal.haircare.service.impl.ClientService;
import anvdmal.haircare.api.dto.LoginRequest;
import anvdmal.haircare.api.dto.LoginResponse;
import anvdmal.haircare.api.dto.RegisterRequest;
import anvdmal.haircare.api.dto.RegisterResponse;
import anvdmal.haircare.api.endpoints.ClientApi;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClientController implements ClientApi {
    private IClientService clientService;

    @Autowired
    public void setClientService(ClientService clientService) {
        this.clientService = clientService;
    }

    @Override
    public RegisterResponse register(@Valid RegisterRequest request) {
        return clientService.register(request);
    }

    @Override
    public LoginResponse login(@Valid LoginRequest request) {
        return clientService.login(request);
    }

    @Override
    public void logout(String email) {
        clientService.logout(email);
    }
}