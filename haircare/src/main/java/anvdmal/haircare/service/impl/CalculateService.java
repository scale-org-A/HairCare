package anvdmal.haircare.service.impl;

import anvdmal.haircare.CalculateGrpcResponse;
import anvdmal.haircare.config.RabbitMQConfig;
import anvdmal.haircare.entity.CareService;
import anvdmal.haircare.grpc.CalculateGrpcClient;
import anvdmal.haircare.repository.impl.CareServiceRepository;
import anvdmal.haircare.repository.impl.HairDensityRepository;
import anvdmal.haircare.repository.impl.HairLengthRepository;
import anvdmal.haircare.repository.impl.HairTypeRepository;
import anvdmal.haircare.service.ICalculateService;
import anvdmal.haircare.service.casheModel.Draft;
import anvdmal.haircare.api.dto.CalculateRequest;
import anvdmal.haircare.api.dto.CalculateResponse;
import anvdmal.haircare.api.exception.CalculationFailedException;
import anvdmal.haircare.api.exception.ResourceNotFoundException;
import anvdmal.haircare.events.CalculatedEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CalculateService implements ICalculateService {
    private CareServiceRepository careServiceRepository;
    private HairTypeRepository hairTypeRepository;
    private HairLengthRepository hairLengthRepository;
    private HairDensityRepository hairDensityRepository;
    private CalculateGrpcClient calculateClient;
    private DraftService draftService;
    private RabbitTemplate rabbitTemplate;

    @Override
    public CalculateResponse calculate(CalculateRequest request) {
        CalculateGrpcResponse grpcResponse;

        CareService service = careServiceRepository.findByName(request.service())
                .orElseThrow(() -> new ResourceNotFoundException("Care service"));

        hairTypeRepository.findByName(request.hairType())
                .orElseThrow(() -> new ResourceNotFoundException("HairType"));
        hairLengthRepository.findByName(request.hairLength())
                .orElseThrow(() -> new ResourceNotFoundException("HairLength"));
        hairDensityRepository.findByName(request.hairDensity())
                .orElseThrow(() -> new ResourceNotFoundException("HairDensity"));

        try {
            grpcResponse = calculateClient.calculate(
                    service.getBasePrice(),
                    service.getBaseDuration(),
                    request.hairType(),
                    request.hairLength(),
                    request.hairDensity()
            );
        } catch (Exception e) {
            throw new CalculationFailedException("Failed to calculate price by gRPC", e);
        }

        Draft draft = new Draft(request.clientId(), service.getId(), grpcResponse.getPrice(), grpcResponse.getDuration());
        draftService.put(draft.getDraftId(), draft);

        CalculatedEvent event = new CalculatedEvent(request.clientId(), request.service(), request.hairType(),
                request.hairLength(), request.hairDensity(), grpcResponse.getPrice(), grpcResponse.getDuration());
        rabbitTemplate.convertAndSend(RabbitMQConfig.FANOUT_EXCHANGE, "", event);

        return new CalculateResponse(draft.getDraftId(), request.clientId(), request.service(), grpcResponse.getPrice(), grpcResponse.getDuration());
    }

    @Autowired
    public void setCareServiceRepository(CareServiceRepository careServiceRepository) {
        this.careServiceRepository = careServiceRepository;
    }

    @Autowired
    public void setHairTypeRepository(HairTypeRepository hairTypeRepository) {
        this.hairTypeRepository = hairTypeRepository;
    }

    @Autowired
    public void setHairLengthRepository(HairLengthRepository hairLengthRepository) {
        this.hairLengthRepository = hairLengthRepository;
    }

    @Autowired
    public void setHairDensityRepository(HairDensityRepository hairDensityRepository) {
        this.hairDensityRepository = hairDensityRepository;
    }

    @Autowired
    public void setCalculateClient(CalculateGrpcClient calculateClient) {
        this.calculateClient = calculateClient;
    }

    @Autowired
    public void setDraftService(DraftService draftService) {
        this.draftService = draftService;
    }

    @Autowired
    public void setRabbitTemplate(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }
}
