package com.example.demo.entity.kafkaconnect;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KafkaConnectRequest {

    @JsonProperty("name")
    private String name;

    @JsonProperty("config")
    private PostgresConnectorConfig config;

}