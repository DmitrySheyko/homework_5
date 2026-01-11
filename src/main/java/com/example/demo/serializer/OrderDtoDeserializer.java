package com.example.demo.serializer;

import com.example.demo.dto.OrderDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.serialization.Deserializer;
import org.springframework.stereotype.Component;

/*
 Класс десериализатора OrderDto.
*/
@Slf4j
@Component
public class OrderDtoDeserializer implements Deserializer<OrderDto> {

    private final ObjectMapper objectMapper;

    public OrderDtoDeserializer() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Override
    public OrderDto deserialize(String topic, byte[] data) {
        try {
            return objectMapper.readValue(data, OrderDto.class);
        } catch (Exception e) {
            log.warn(e.getMessage());
            return null;
        }
    }

}