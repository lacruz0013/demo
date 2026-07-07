package com.code.demo.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Data
@Component
@ConfigurationProperties(prefix = "sensor")
public class SensorProperties {

    private Map<String, SensorConfig> configs = new HashMap<>();

    @Data
    public static class SensorConfig {
        private int port;
        private double threshold;
    }
}