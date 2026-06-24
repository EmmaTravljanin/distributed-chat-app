package com.chatapp.messageservice.rabbitmq;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class MessageConsumer {

    @RabbitListener(queues = "messages")
    public void receiveMessage(String message) {

        System.out.println(
                "Received message from RabbitMQ: "
                        + message
        );
    }
}