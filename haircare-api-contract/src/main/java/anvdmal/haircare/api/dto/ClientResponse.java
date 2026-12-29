package anvdmal.haircare.api.dto;

import java.util.UUID;

public record ClientResponse(UUID id, String name, String email) {}