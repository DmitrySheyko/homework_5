package com.example.demo.client;

import com.example.demo.entity.kafkaconnect.KafkaConnectRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

 /*
 Клиент для отправки сообщений в kafka-Сonnect
 */
@FeignClient(name = "kafka-connect-client", url = "http://kafka-connect:8083")
public interface KafkaConnectClient {

    @GetMapping("/")
    String healthCheck();

    @PostMapping("/connectors")
    String addConnector(@RequestBody KafkaConnectRequest kafkaConnectRequest);

}