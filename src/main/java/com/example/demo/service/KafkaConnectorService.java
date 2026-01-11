package com.example.demo.service;

import com.example.demo.client.KafkaConnectClient;
import com.example.demo.entity.kafkaconnect.KafkaConnectRequest;
import com.example.demo.entity.kafkaconnect.PostgresConnectorConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaConnectorService {

    private final KafkaConnectClient kafkaConnectClient;

    /*
    Метод создает сообщение для инициации Debezium коннектора
    и отправляет его в Kafka Connect через KafkaConnectClient
     */
    public void initDebeziumConnector() {
        PostgresConnectorConfig config = PostgresConnectorConfig.builder()
                .connectorClass("io.debezium.connector.postgresql.PostgresConnector")
                .databaseHostname("postgres")
                .databasePort("5432")
                .databaseUser("postgres_5")
                .databasePassword("postgres_5")
                .databaseDbname("homework_5_db")
                .databaseServerName("postgres")
                .tableWhitelist("public.users,public.orders")
                .topicPrefix("dbz")
                .topicCreationEnable(Boolean.TRUE)
                .topicCreationDefaultPartitions(1)
                .topicCreationDefaultReplicationFactor(3)
                .transforms("unwrap")
                .transformsUnwrapType("io.debezium.transforms.ExtractNewRecordState")
                .transformsUnwrapDropTombstones(Boolean.TRUE)
                .transformsUnwrapDeleteHandlingMode("rewrite")
                .skippedOperations("none")
                .build();

        KafkaConnectRequest request = KafkaConnectRequest.builder()
                .name("debezium-connector")
                .config(config)
                .build();

        String response = kafkaConnectClient.addConnector(request);
        log.info("Ответ на запрос добавления коннектора: %s".formatted(response));
    }

}