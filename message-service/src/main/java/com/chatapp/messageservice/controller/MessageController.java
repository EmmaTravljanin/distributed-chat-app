package com.chatapp.messageservice.controller;

import com.chatapp.messageservice.model.Message;
import com.chatapp.messageservice.repository.MessageRepository;
import com.chatapp.messageservice.rabbitmq.MessageProducer;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageRepository messageRepository;

    private final MessageProducer messageProducer;

    public MessageController(
            MessageRepository messageRepository,
            MessageProducer messageProducer
    ) {
        this.messageRepository = messageRepository;
        this.messageProducer = messageProducer;
    }

    @PostMapping
    public Message createMessage(
            @RequestBody Message message
    ) {

        Message savedMessage =
                messageRepository.save(message);

        messageProducer.sendMessage(
                message.getContent()
        );

        return savedMessage;
    }

    @GetMapping
    public List<Message> getMessages() {
        return messageRepository.findAll();
    }
}