package ru.greatstep.kafkalessonproducertwo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.greatstep.kafkalessonproducertwo.models.UserDto;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class KafkaProducer {

    private final KafkaTemplate<String, UserDto> kafkaTemplate;

    public void sendUser(UserDto userDto) {
        var key  = UUID.randomUUID().toString();
        kafkaTemplate.send("users-topic", key, userDto);
    }
}
