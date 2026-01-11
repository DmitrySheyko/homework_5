package com.example.demo.dto;

import com.example.demo.serializer.MicroTimestampDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * DTO для получения данных из консьюмера UserConsumer
 */
@Data
public class UserDto {

    @JsonProperty("id")
    private Long id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("email")
    private String email;

    @JsonProperty("created_at")
    @JsonDeserialize(using = MicroTimestampDeserializer.class)
    private LocalDateTime createdAt;

}