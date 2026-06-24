package com.chatapp.userservice.grpc;

import com.chatapp.userservice.model.User;
import com.chatapp.userservice.repository.UserRepository;
import io.grpc.stub.StreamObserver;
import org.springframework.stereotype.Service;

@Service
public class UserGrpcService extends UserServiceGrpc.UserServiceImplBase {

    private final UserRepository userRepository;

    public UserGrpcService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void getUser(
            UserRequest request,
            StreamObserver<UserResponse> responseObserver
    ) {

        User user = userRepository
                .findByName(request.getUsername())
                .orElse(null);

        UserResponse response = UserResponse.newBuilder()
                .setUsername(user.getName())
                .setEmail(user.getEmail())
                .build();

        responseObserver.onNext(response);

        responseObserver.onCompleted();
    }
}