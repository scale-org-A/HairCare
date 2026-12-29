package anvdmal.haircare.grpc;

import anvdmal.haircare.CalculateGrpcRequest;
import anvdmal.haircare.CalculateGrpcResponse;
import anvdmal.haircare.CalculateServiceGrpc;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
public class CalculateGrpcClient {
    @GrpcClient("calculate-service")
    private CalculateServiceGrpc.CalculateServiceBlockingStub calculateStub;

    public CalculateGrpcResponse calculate(int basePrice, int baseDuration, String hairType, String hairLength, String hairDensity) {
        CalculateGrpcRequest request = CalculateGrpcRequest.newBuilder()
                .setBasePrice(basePrice)
                .setBaseDuration(baseDuration)
                .setHairType(hairType)
                .setHairLength(hairLength)
                .setHairDensity(hairDensity)
                .build();
        return calculateStub.calculate(request);
    }
}
