package com.chatapp.messageservice.repository;

import com.chatapp.messageservice.model.Message;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MessageRepository
        extends MongoRepository<Message, String> {
}