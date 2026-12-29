package anvdmal.haircare.graphql;

import anvdmal.haircare.service.IAppointmentService;
import anvdmal.haircare.service.ICareServiceService;
import anvdmal.haircare.service.IClientService;
import anvdmal.haircare.service.impl.AppointmentService;
import anvdmal.haircare.service.impl.CareServiceService;
import anvdmal.haircare.service.impl.ClientService;
import anvdmal.haircare.api.dto.*;
import com.netflix.graphql.dgs.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.*;
import java.util.*;
import java.util.UUID;

@DgsComponent
public class AppointmentDataFetcher {

    private IAppointmentService appointmentService;
    private IClientService clientService;
    private ICareServiceService careServiceService;

    @Autowired
    public void setAppointmentService(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @Autowired
    public void setClientService(ClientService clientService) {
        this.clientService = clientService;
    }

    @Autowired
    public void setCareServiceService(CareServiceService careServiceService) {
        this.careServiceService = careServiceService;
    }

    @DgsQuery
    public AppointmentResponse appointment(@InputArgument UUID id) {
        return appointmentService.getAppointmentById(id);
    }

    @DgsQuery
    public List<AppointmentResponse> appointments(@InputArgument UUID clientId) {
        return clientId != null
                ? appointmentService.getAppointmentsByClientId(clientId)
                : appointmentService.getAllAppointments();
    }

    @DgsData(parentType = "AppointmentResponse", field = "client")
    public ClientResponse getClient(DgsDataFetchingEnvironment dfe) {
        AppointmentResponse appointment = dfe.getSource();
        return clientService.getClientById(appointment.getClient());
    }

    @DgsData(parentType = "AppointmentResponse", field = "service")
    public CareServiceResponse getService(DgsDataFetchingEnvironment dfe) {
        AppointmentResponse appointment = dfe.getSource();
        return careServiceService.getCareServiceByName(appointment.getService());
    }

    @DgsQuery
    public List<String> availableSlots(@InputArgument UUID draftId, @InputArgument String date) {
        LocalDate parsedDate = LocalDate.parse(date);
        return appointmentService.getAvailableSlots(draftId, parsedDate)
                .stream()
                .map(LocalTime::toString)
                .toList();
    }

    @DgsMutation
    public AppointmentResponse createAppointment(@InputArgument("input") Map<String, Object> input) {
        AppointmentRequest request = new AppointmentRequest(
                UUID.fromString((String) input.get("draftId")),
                LocalDateTime.parse((String) input.get("startTime"))
        );
        return appointmentService.createAppointment(request);
    }

    @DgsMutation
    public AppointmentResponse cancelAppointment(@InputArgument UUID id) {
        return appointmentService.cancelAppointment(id);
    }
}