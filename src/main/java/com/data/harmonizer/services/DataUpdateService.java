package com.data.harmonizer.services;

import com.data.harmonizer.components.SecurityComponent;
import io.grpc.stub.StreamObserver;
import org.data.harmonizer.proto.DataUpdateProto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.grpc.server.service.GrpcService;
import protobuf.org.data.harmonizer.proto.DataUpdateServiceGrpc;
import protobuf.org.data.harmonizer.proto.DataUpdateProto.*;

import java.util.List;

@GrpcService
public class DataUpdateService extends DataUpdateServiceGrpc.DataUpdateServiceImplBase {

    @Autowired
    private SecurityComponent securityComponent;

    @Override
    public void sendUpdateRequest(DataUpdateRequest request, StreamObserver<DataUpdateResponse> responseObserver) {
        try {
            String data = this.securityComponent.decrypt(request.getData());

            System.out.println(request.getRowId());
            System.out.println(data);
        } catch(Exception e) {
            int a = 0;
        }

        responseObserver.onNext(
            DataUpdateResponse.newBuilder()
                .setRowId("123")
                .setTableName("some_table")
                .setSuccess(false)
                .build()
        );

        responseObserver.onCompleted();
    }

    @Override
    public void receiveUpdateResponse(DataUpdateResponse request, StreamObserver<DataUpdateResponse> responseObserver) {
        super.receiveUpdateResponse(request, responseObserver);
    }

    // Stream test
    @Override
    public void receiveUpdateResponses(DataUpdateResponse request, StreamObserver<DataUpdateResponse> responseObserver) {
        List<String> fruits = List.of(
            "Apple", "Orange", "Starfruit"
        );

        for (String fruit : fruits) {
            responseObserver.onNext(
                DataUpdateResponse.newBuilder()
                    .setRowId("123")
                    .setTableName(String.format("Don't forget to wash your %s", fruit))
                    .setSuccess(false)
                    .build()
            );

            try {
                Thread.sleep(2500);
            } catch (InterruptedException e) {
                System.out.println("The thread consumed too much coffee and could not sleep :(");
            }
        }

        // All done!
        responseObserver.onCompleted();
    }
}
