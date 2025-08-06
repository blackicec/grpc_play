package com.data.harmonizer.services;

import io.grpc.stub.StreamObserver;
import protobuf.org.data.harmonizer.proto.PingProto;
import protobuf.org.data.harmonizer.proto.PingServiceGrpc;

public class PingService extends PingServiceGrpc.PingServiceImplBase {
    @Override
    public void ping(PingProto.PingRequest request, StreamObserver<PingProto.PongResponse> responseObserver) {
        super.ping(request, responseObserver);
    }
}
