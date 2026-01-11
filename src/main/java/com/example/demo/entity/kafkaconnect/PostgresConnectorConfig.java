package com.example.demo.entity.kafkaconnect;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PostgresConnectorConfig {

    @JsonProperty("connector.class")
    private String connectorClass;

    @JsonProperty("database.hostname")
    private String databaseHostname;

    @JsonProperty("database.port")
    private String databasePort;

    @JsonProperty("database.user")
    private String databaseUser;

    @JsonProperty("database.password")
    private String databasePassword;

    @JsonProperty("database.dbname")
    private String databaseDbname;

    @JsonProperty("database.server.name")
    private String databaseServerName;

    @JsonProperty("table.whitelist")
    private String tableWhitelist;

    @JsonProperty("transforms")
    private String transforms;

    @JsonProperty("transforms.unwrap.type")
    private String transformsUnwrapType;

    @JsonProperty("transforms.unwrap.drop.tombstones")
    private Boolean transformsUnwrapDropTombstones;

    @JsonProperty("transforms.unwrap.delete.handling.mode")
    private String transformsUnwrapDeleteHandlingMode;

    @JsonProperty("topic.prefix")
    private String topicPrefix;

    @JsonProperty("topic.creation.enable")
    private Boolean topicCreationEnable;

    @JsonProperty("topic.creation.default.replication.factor")
    private Integer topicCreationDefaultReplicationFactor;

    @JsonProperty("topic.creation.default.partitions")
    private Integer topicCreationDefaultPartitions;

    @JsonProperty("skipped.operations")
    private String skippedOperations;

    @JsonProperty("transforms.timestamp.type")
    private String transformsTimestampType;

    @JsonProperty("transforms.timestamp.field")
    private String transformsTimestampField;

    @JsonProperty("transforms.timestamp.target.type")
    private String transformsTimestampTargetType;

    @JsonProperty("transforms.timestamp.format")
    private String transformsTimestampFormat;

}
