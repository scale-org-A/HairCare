package anvdmal.haircare.controller;

import anvdmal.haircare.assembler.CareServiceModelAssembler;
import anvdmal.haircare.service.ICareServiceService;
import anvdmal.haircare.service.impl.CareServiceService;
import anvdmal.haircare.api.dto.CareServiceResponse;
import anvdmal.haircare.api.dto.PagedResponse;
import anvdmal.haircare.api.endpoints.CareServiceApi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.hateoas.PagedModel;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class CareServiceController implements CareServiceApi {
    private ICareServiceService careServiceService;
    private CareServiceModelAssembler assembler;
    private PagedResourcesAssembler<CareServiceResponse> pagedResourcesAssembler;

    @Autowired
    public void setCareServiceService(CareServiceService careServiceService) {
        this.careServiceService = careServiceService;
    }

    @Autowired
    public void setAssembler(CareServiceModelAssembler assembler) {
        this.assembler = assembler;
    }

    @Autowired
    public void setPagedResourcesAssembler(PagedResourcesAssembler<CareServiceResponse> pagedResourcesAssembler) {
        this.pagedResourcesAssembler = pagedResourcesAssembler;
    }

    @Override
    public PagedModel<EntityModel<CareServiceResponse>> getAllCareServices(String category, int page, int size) {
        PagedResponse<CareServiceResponse> pagedResponse = careServiceService.getAllCareServices(category, page, size);

        Page<CareServiceResponse> servicePage = new PageImpl<>(
                pagedResponse.content(),
                PageRequest.of(pagedResponse.pageNumber(), pagedResponse.pageSize()),
                pagedResponse.totalElements()
        );

        return pagedResourcesAssembler.toModel(servicePage, assembler);
    }

    @Override
    public EntityModel<CareServiceResponse> getCareServiceById(UUID id) {
        CareServiceResponse response = careServiceService.getCareServiceById(id);
        return assembler.toModel(response);
    }
}
