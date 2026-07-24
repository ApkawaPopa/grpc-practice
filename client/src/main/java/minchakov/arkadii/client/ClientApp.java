package minchakov.arkadii.client;

import io.grpc.ManagedChannelBuilder;
import minchakov.arkadii.FamilyDescriptionServiceGrpc;
import minchakov.arkadii.FamilyDescriptionServiceOuterClass;

public class ClientApp {

    static void main() {
        var channel = ManagedChannelBuilder
            .forTarget("localhost:8080")
            .usePlaintext()
            .build();

        var stub = FamilyDescriptionServiceGrpc.newBlockingStub(channel);

        var request = FamilyDescriptionServiceOuterClass.FamilyDescriptionRequest.newBuilder()
            .addParents(
                FamilyDescriptionServiceOuterClass.Parent.newBuilder()
                    .setName("Mark")
                    .setAge(23)
                    .addChildren(
                        FamilyDescriptionServiceOuterClass.Child.newBuilder()
                            .setName("Ivan")
                            .setAge(3)
                            .build()
                    )
                    .build()
            )
            .build();

        var response = stub.describeFamily(request);

        while (response.hasNext()) {
            System.out.println("Response description from server: " + response.next().getFamilyDescription());
        }

    }
}
