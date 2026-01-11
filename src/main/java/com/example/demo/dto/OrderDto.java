package com.example.demo.dto;

import com.example.demo.serializer.MicroTimestampDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * DTO для получения данных из консьюмера OrderConsumer
 */
@Data
public class OrderDto {

    @JsonProperty("id")
    private Integer id;

    @JsonProperty("user_id")
    private Integer userId;

    @JsonProperty("product_name")
    private String productName;

    @JsonProperty("quantity")
    private Integer quantity;

    @JsonProperty("order_date")
    @JsonDeserialize(using = MicroTimestampDeserializer.class)
    private LocalDateTime orderDate;

}