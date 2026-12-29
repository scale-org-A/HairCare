package anvdmal.haircare.assembler;

import anvdmal.haircare.controller.AppointmentController;
import anvdmal.haircare.controller.CalculateController;
import anvdmal.haircare.api.dto.CalculateResponse;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class CalculateModelAssembler implements RepresentationModelAssembler<CalculateResponse, EntityModel<CalculateResponse>> {
    @Override
    public EntityModel<CalculateResponse> toModel(CalculateResponse response) {
        return EntityModel.of(
                response,
                linkTo(methodOn(CalculateController.class).calculate(null)).withSelfRel(),
                linkTo(methodOn(AppointmentController.class).getAvailableSlots(null, null)).withRel("get-available-slots"),
                linkTo(methodOn(AppointmentController.class).createAppointment(null)).withRel("create-appointment")
        );
    }
}

