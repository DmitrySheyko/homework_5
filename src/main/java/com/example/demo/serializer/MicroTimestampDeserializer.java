package com.example.demo.serializer;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

/*
 Класс делериализатора Timestamp в LocalDateTime
 */
public class MicroTimestampDeserializer extends JsonDeserializer<LocalDateTime> {

    @Override
    public LocalDateTime deserialize(JsonParser parser, DeserializationContext context)
            throws IOException {
        long microseconds = parser.getValueAsLong();

        Instant instant = Instant.ofEpochSecond(
                microseconds / 1_000_000,
                (microseconds % 1_000_000) * 1_000
        );

        return LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
    }

}