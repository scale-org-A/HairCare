package anvdmal.haircare.assembler;

import anvdmal.haircare.controller.AppointmentController;
import anvdmal.haircare.api.dto.AppointmentResponse;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AppointmentModelAssembler implements RepresentationModelAssembler<AppointmentResponse, EntityModel<AppointmentResponse>> {
    @Override
    public EntityModel<AppointmentResponse> toModel(AppointmentResponse appointment) {
        EntityModel<AppointmentResponse> model = EntityModel.of(
                appointment,
                linkTo(methodOn(AppointmentController.class).getAppointmentById(appointment.getId())).withSelfRel(),
                linkTo(methodOn(AppointmentController.class).getAllAppointments()).withRel("appointments"),
                linkTo(methodOn(AppointmentController.class).getAppointmentsByClientId(appointment.getClient())).withRel("client-appointments")
        );

        if (appointment.isActive()) {
            model.add(
                    linkTo(methodOn(AppointmentController.class).cancelAppointment(appointment.getId()))
                            .withRel("cancel")
            );
        }

        return model;
    }

    @Override
    public CollectionModel<EntityModel<AppointmentResponse>> toCollectionModel(Iterable<? extends AppointmentResponse> appointments) {
        return RepresentationModelAssembler.super.toCollectionModel(appointments)
                .add(linkTo(methodOn(AppointmentController.class).getAllAppointments()).withSelfRel());
    }
}
