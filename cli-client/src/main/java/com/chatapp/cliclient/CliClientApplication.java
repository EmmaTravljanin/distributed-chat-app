package com.chatapp.cliclient;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class CliClientApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(CliClientApplication.class, args);
    }

    @Override
    public void run(String... args) {
// Replace with a valid JWT from Auth Service
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJVc2VyIiwiaWF0IjoxNzgwNTE5NjQ0LCJleHAiOjE3ODA1MjMyNDR9.NcT_H_yBhqmD_LYamAXOVe6J5eEn3bk3qKVx04UdAcA";

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);

        HttpEntity<String> entity =
                new HttpEntity<>(headers);

        ResponseEntity<String> response =
                restTemplate.exchange(
                        "http://localhost:8081/bff/messages",
                        HttpMethod.GET,
                        entity,
                        String.class
                );

        System.out.println("Messages:");
        System.out.println(response.getBody());
    }
}