package com.example.demo.serializer;

import com.example.demo.dto.UserDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.serialization.Deserializer;
import org.springframework.stereotype.Component;

/*
 Класс десериализатора UserDto.
*/
@Slf4j
@Component
public class UserDtoDeserealizer implements Deserializer<UserDto> {

    private final ObjectMapper objectMapper;

    public UserDtoDeserealizer() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Override
    public UserDto deserialize(String topic, byte[] data) {
        try {
            return objectMapper.readValue(data, UserDto.class);
        } catch (Exception e) {
            log.warn(e.getMessage());
            return null;
        }
    }

}