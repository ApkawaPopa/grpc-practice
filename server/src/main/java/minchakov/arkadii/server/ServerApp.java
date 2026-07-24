package minchakov.arkadii.server;

import io.grpc.ServerBuilder;

import java.io.IOException;

public class ServerApp {
    static void main() throws IOException, InterruptedException {
        var server = ServerBuilder.forPort(8080)
                                  .addService(new FamilyDescriptionServiceImpl())
                                  .build();
        server.start();
        server.awaitTermination();;
    }
}
