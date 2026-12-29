package anvdmal.haircare.controller;

import org.springframework.hateoas.Link;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api")
public class RootController {

    @GetMapping
    public RepresentationModel<?> getRoot() {
        RepresentationModel<?> rootModel = new RepresentationModel<>();
        rootModel.add(
                linkTo(methodOn(RootController.class).getRoot()).withSelfRel(),
                linkTo(methodOn(CareServiceController.class).getAllCareServices(null, 0, 10)).withRel("care-services"),
                linkTo(methodOn(AppointmentController.class).getAllAppointments()).withRel("appointments"),
                linkTo(methodOn(CalculateController.class).calculate(null)).withRel("calculate"),
                linkTo(methodOn(RootController.class).getRoot()).slash("swagger-ui.html").withRel("documentation")
        );

        return rootModel;
    }
}