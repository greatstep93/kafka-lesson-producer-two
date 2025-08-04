package ru.greatstep.kafkalessonproducertwo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.greatstep.kafkalessonproducertwo.models.UserDto;
import ru.greatstep.kafkalessonproducertwo.service.KafkaProducer;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final KafkaProducer kafkaProducer;

    @PostMapping("/user")
    public void sendUser(@RequestBody UserDto userDto) {
        kafkaProducer.sendUser(userDto);
    }
}
