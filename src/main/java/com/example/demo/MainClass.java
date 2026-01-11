package com.example.demo;

import com.example.demo.client.KafkaConnectClient;
import com.example.demo.entity.User;
import com.example.demo.service.KafkaConnectorService;
import com.example.demo.service.OrderConsumerService;
import com.example.demo.service.OrderService;
import com.example.demo.service.UserConsumerService;
import com.example.demo.service.UserService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component
@RequiredArgsConstructor
public class MainClass {

    private final static String BOOTSTRAP_SERVERS = "kafka-0:9092,kafka-1:9092,kafka-2:9092";

    private final UserService userService;
    private final OrderService orderService;
    private final KafkaConnectClient kafkaConnectClient;
    private final UserConsumerService userConsumerService;
    private final OrderConsumerService orderConsumerService;
    private final KafkaConnectorService kafkaConnectorService;

    @PostConstruct
    public void init() {

        // Ждем пока запустится Kafka
        waitForKafka(BOOTSTRAP_SERVERS);

        // Ждем пока запустится Kafka-Connect
        waitKafkaConnect();

        // Отправляем запрос в Kafka-Connect для создания коннектора
        kafkaConnectorService.initDebeziumConnector();

        // Создаем и записываем в БД тестовые сущности User и Order
        createTestData();

        // Создаем и запускаем консьюмер для получения UserDto, которые kafka-connect получил из БД
        userConsumerService.initAndStartConsumer(BOOTSTRAP_SERVERS);

        // Создаем и запускаем консьюмер для получения OrderDto, которые kafka-connect получил из БД
        orderConsumerService.initAndStartConsumer(BOOTSTRAP_SERVERS);

    }

    /*
    Ждем запуска Kafka
    */
    public void waitForKafka(String bootstrapServers) {
        try (AdminClient adminClient = AdminClient.create(Map.of(
                AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers
        ))) {
            for (int i = 0; i <= 50; i++) {
                try {
                    adminClient.listTopics().names().get(2, TimeUnit.SECONDS);
                    log.info("Kafka is ready!");
                    return;
                } catch (Exception e) {
                    Thread.sleep(2000);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Kafka not ready: " + e);
        }
    }

    /*
    Ждем запуска Kafka-Connect
    */
    public void waitKafkaConnect() {
        try {
            for (int i = 0; i <= 50; i++) {
                try {
                    String health = kafkaConnectClient.healthCheck();
                    if (health.contains("version")) {
                        log.info("Kafka-Connect is ready");
                        return;
                    }
                } catch (Exception e) {
                    log.info("Waiting for Kafka-Connect: " + e.getMessage());
                    Thread.sleep(5000);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Kafka-connect not ready: " + e);
        }
    }


    /*
    Создаем и записываем в БД тестовые сущности User и Order
    */
    private void createTestData() {
        User user = userService.createuser("John Doe", "john@example.com");
        orderService.createOrder(user, "Product A", 2);
        orderService.createOrder(user, "Product B", 1);

        user = userService.createuser("Jane Smith", "jane@example.com");
        orderService.createOrder(user, "Product C", 5);

        user = userService.createuser("Alice Johnson", "alice@example.com");
        orderService.createOrder(user, "Product D", 3);

        user = userService.createuser("Bob Brown", "bob@example.com");
        orderService.createOrder(user, "Product E", 4);
    }

}