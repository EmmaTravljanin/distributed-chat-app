package com.chatapp.bffservice.controller;

import com.chatapp.bffservice.dto.LoginRequest;
import com.chatapp.bffservice.dto.Message;
import com.chatapp.bffservice.dto.User;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
public class BffController {

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/bff/login")
    public String login(
            @RequestBody LoginRequest request
    ) {

        return restTemplate.postForObject(
                "http://localhost:8080/login",
                request,
                String.class
        );
    }

    @PostMapping("/bff/users")
    public Object createUser(
            @RequestBody User user
    ) {

        return restTemplate.postForObject(
                "http://localhost:8083/users",
                user,
                Object.class
        );
    }

    @PostMapping("/bff/messages")
    public Object createMessage(
            @RequestBody Message message
    ) {

        return restTemplate.postForObject(
                "http://localhost:8082/messages",
                message,
                Object.class
        );
    }

    @GetMapping("/bff/messages")
    public String getMessages(
            @RequestHeader("Authorization")
            String token
    ) {

        HttpHeaders headers = new HttpHeaders();

        headers.set(
                "Authorization",
                token
        );

        HttpEntity<String> entity =
                new HttpEntity<>(headers);

        ResponseEntity<String> response =
                restTemplate.exchange(
                        "http://localhost:8082/messages",
                        HttpMethod.GET,
                        entity,
                        String.class
                );

        return response.getBody();
    }
}