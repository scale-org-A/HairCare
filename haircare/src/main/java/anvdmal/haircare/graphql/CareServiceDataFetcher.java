package anvdmal.haircare.graphql;

import anvdmal.haircare.service.ICareServiceService;
import anvdmal.haircare.service.impl.CareServiceService;
import anvdmal.haircare.api.dto.CareServiceResponse;
import anvdmal.haircare.api.dto.PagedResponse;
import com.netflix.graphql.dgs.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.UUID;

@DgsComponent
public class CareServiceDataFetcher {

    private ICareServiceService careServiceService;

    @Autowired
    public void setCareServiceService(CareServiceService careServiceService) {
        this.careServiceService = careServiceService;
    }

    @DgsQuery
    public CareServiceResponse careService(@InputArgument UUID id) {
        return careServiceService.getCareServiceById(id);
    }

    @DgsQuery
    public List<CareServiceResponse> careServices(
            @InputArgument String category,
            @InputArgument Integer page,
            @InputArgument Integer size
    ) {
        PagedResponse<CareServiceResponse> paged = careServiceService.getAllCareServices(category, page, size);
        return paged.content();
    }
}

