package anvdmal.haircare.graphql;

import anvdmal.haircare.service.IClientService;
import anvdmal.haircare.service.impl.ClientService;
import anvdmal.haircare.api.dto.LoginRequest;
import anvdmal.haircare.api.dto.LoginResponse;
import anvdmal.haircare.api.dto.RegisterRequest;
import anvdmal.haircare.api.dto.RegisterResponse;
import com.netflix.graphql.dgs.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;

@DgsComponent
public class ClientDataFetcher {
    private IClientService clientService;

    @Autowired
    public void setClientService(ClientService clientService) {
        this.clientService = clientService;
    }

    @DgsMutation
    public RegisterResponse register(@InputArgument("input") Map<String, Object> input) {
        RegisterRequest request = new RegisterRequest(
                (String) input.get("name"),
                (String) input.get("email"),
                (String) input.get("password")
        );
        return clientService.register(request);
    }

    @DgsMutation
    public LoginResponse login(@InputArgument("input") Map<String, Object> input) {
        LoginRequest request = new LoginRequest(
                (String) input.get("email"),
                (String) input.get("password")
        );
        return clientService.login(request);
    }

    @DgsMutation
    public String logout(@InputArgument String email) {
        clientService.logout(email);
        return "Logout successful";
    }
}
