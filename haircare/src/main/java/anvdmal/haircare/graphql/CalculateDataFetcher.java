package anvdmal.haircare.graphql;

import anvdmal.haircare.service.impl.CalculateService;
import anvdmal.haircare.service.ICalculateService;
import anvdmal.haircare.api.dto.CalculateRequest;
import anvdmal.haircare.api.dto.CalculateResponse;
import com.netflix.graphql.dgs.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;
import java.util.UUID;

@DgsComponent
public class CalculateDataFetcher {
    private ICalculateService calculateService;

    @Autowired
    public void setCalculateService(CalculateService calculateService) {
        this.calculateService = calculateService;
    }

    @DgsQuery
    public CalculateResponse calculate(@InputArgument("input") Map<String, Object> input) {
        CalculateRequest request = new CalculateRequest(
                UUID.fromString((String) input.get("clientId")),
                (String) input.get("service"),
                (String) input.get("hairType"),
                (String) input.get("hairLength"),
                (String) input.get("hairDensity")
        );
        return calculateService.calculate(request);
    }
}

