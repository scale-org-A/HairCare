package anvdmal.haircare.service;

import anvdmal.haircare.api.dto.*;

import java.util.UUID;

public interface IClientService {
    ClientResponse getClientById(UUID id);
    RegisterResponse register(RegisterRequest requestDto);
    LoginResponse login(LoginRequest requestDto);
    void logout(String email);
}
