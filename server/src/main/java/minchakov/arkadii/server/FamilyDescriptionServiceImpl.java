package minchakov.arkadii.server;

import io.grpc.stub.StreamObserver;
import minchakov.arkadii.FamilyDescriptionServiceGrpc;
import minchakov.arkadii.FamilyDescriptionServiceOuterClass.FamilyDescriptionRequest;
import minchakov.arkadii.FamilyDescriptionServiceOuterClass.FamilyDescriptionResponse;

import java.util.List;

public class FamilyDescriptionServiceImpl extends FamilyDescriptionServiceGrpc.FamilyDescriptionServiceImplBase {

    @Override
    public void describeFamily(
        FamilyDescriptionRequest request,
        StreamObserver<FamilyDescriptionResponse> observer
    ) {
        var parents = request.getParentsList();
        var parentsDescription = new StringBuilder();
        var childrenDescription = new StringBuilder();
        for (var parent : parents) {
            if (parent != null) {
                parentsDescription.append(parent.getName()).append(" ").append(parent.getAge()).append(", ");
                for (var child : parent.getChildrenList()) {
                    if (child != null) {
                        childrenDescription.append(child.getName()).append(" ").append(child.getAge()).append(", ");
                    }
                }
            }
        }
        for (var description : List.of(parentsDescription, childrenDescription)) {
            if (description.isEmpty()) {
                description.append("no description");
            } else {
                description.setLength(description.length() - 2);
            }
        }

        for (int i = 0; i < 10000; i++) {
            var response = FamilyDescriptionResponse.newBuilder().setFamilyDescription(String.format(
                "Parents description: %s; children description: %s; iteration: %d",
                parentsDescription,
                childrenDescription,
                i
            )).build();

            observer.onNext(response);

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        observer.onCompleted();
    }
}
