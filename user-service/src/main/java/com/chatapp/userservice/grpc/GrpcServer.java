package com.chatapp.userservice.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class GrpcServer {

    private final UserGrpcService userGrpcService;

    private Server server;

    public GrpcServer(UserGrpcService userGrpcService) {
        this.userGrpcService = userGrpcService;
    }

    @PostConstruct
    public void start() throws Exception {

        server = ServerBuilder
                .forPort(9090)
                .addService(userGrpcService)
                .build()
                .start();

        System.out.println(
                "gRPC Server started on port 9090"
        );
    }

    @PreDestroy
    public void stop() {

        if (server != null) {
            server.shutdown();
        }
    }
}