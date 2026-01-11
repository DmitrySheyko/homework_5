package com.example.demo.service;

import com.example.demo.dto.OrderDto;
import com.example.demo.serializer.OrderDtoDeserializer;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Collections;
import java.util.Properties;

@Slf4j
@Service
public class OrderConsumerService {

    private static final String TOPIC_NAME = "dbz.public.orders";

    /*
    Запускаем консьюмер в цикле.
    */
    public void initAndStartConsumer(String bootstrapServers) {

        try (KafkaConsumer<String, OrderDto> consumer = initConsumer(bootstrapServers)) {

            consumer.subscribe(Collections.singleton(TOPIC_NAME));

            int counter = 0;

            // По заданию должны получить 5 значений, поэтому поставил такое ограничение.
            while (counter < 5) {
                ConsumerRecords<String, OrderDto> records = consumer.poll(Duration.ofMillis(3000));

                if (records.count() == 0) {
                    continue;
                }

                for (ConsumerRecord<String, OrderDto> record : records) {
                    if (record.value() != null) {
                        OrderDto order = record.value();
                        log.info("OrderConsumer. Получен order: %s".formatted(order.toString()));
                        counter++;
                    }
                }
            }
        }
    }

    /*
    Создаем и возвращаем консьюмер.
    */
    public KafkaConsumer<String, OrderDto> initConsumer(String bootstrapServers) {
        Properties props = new Properties();

        // Адрес брокера Kafka.
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);

        // Название группы консьюмеров.
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "consumer_group_order");

        // Объявляем с сериализатор для ключа.
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, "org.apache.kafka.common.serialization.StringDeserializer");

        // Объявляем с десериализатор для value обернутый в ErrorHandlingDeserializer.
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);

        // Связываем ErrorHandlingDeserializer с OrderDtoDeserializer.
        props.put(ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS, OrderDtoDeserializer.class.getName());

        // Порядок обработки сообщений (с самого раннего).
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");

        // Автоматический коммит после получения каждого сообщения.
        props.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, "true");

        // Время в течение которого координатор группу консьмеров ждет отклика от консьюмера, прежде чем считать его не работающим.
        props.put(ConsumerConfig.SESSION_TIMEOUT_MS_CONFIG, "10000");

        return new KafkaConsumer<>(props);
    }

}