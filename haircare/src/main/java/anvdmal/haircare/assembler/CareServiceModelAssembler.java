package anvdmal.haircare.assembler;

import anvdmal.haircare.api.dto.CareServiceResponse;
import anvdmal.haircare.controller.CareServiceController;
import anvdmal.haircare.controller.CalculateController;
import org.springframework.hateoas.*;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class CareServiceModelAssembler implements RepresentationModelAssembler<CareServiceResponse, EntityModel<CareServiceResponse>> {

    @Override
    public EntityModel<CareServiceResponse> toModel(CareServiceResponse careService) {
        return EntityModel.of(
                careService,
                linkTo(methodOn(CareServiceController.class).getCareServiceById(careService.getId())).withSelfRel(),
                linkTo(methodOn(CareServiceController.class).getAllCareServices(null, 0, 10)).withRel("services"),
                linkTo(methodOn(CalculateController.class).calculate(null)).withRel("calculate")
        );
    }
}