package anvdmal.haircare.calculate;

import anvdmal.haircare.calc.CalculateGrpcRequest;
import anvdmal.haircare.calc.CalculateGrpcResponse;
import anvdmal.haircare.calc.CalculateServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class CalculateServiceImpl extends CalculateServiceGrpc.CalculateServiceImplBase {

    private final HairFactors hairFactors;

    public CalculateServiceImpl(HairFactors hairFactors) {
        this.hairFactors = hairFactors;
    }

    @Override
    public void calculate(CalculateGrpcRequest request, StreamObserver<CalculateGrpcResponse> responseObserver) {

        double factor = hairFactors.getFactor(
                request.getHairType(),
                request.getHairLength(),
                request.getHairDensity()
        );

        int price = (int) Math.round(request.getBasePrice() * factor);
        int duration = (int) Math.round(request.getBaseDuration() * factor);

        price = ((price + 50) / 100) * 100;   // до ближайших 100
        duration = ((duration + 5) / 10) * 10; // до ближайших 10

        CalculateGrpcResponse response = CalculateGrpcResponse.newBuilder()
                .setPrice(price)
                .setDuration(duration)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
