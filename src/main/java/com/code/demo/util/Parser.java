package com.code.demo.util;

import com.code.demo.model.Measurement;
import com.code.demo.model.Sensor;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;


public class Parser {

    public static Measurement parse(String message,
                                    Sensor type){

        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Message cannot be null or empty.");
        }

        Map<String, String> values = Arrays.stream(message.split(";"))
                .map(s -> s.split("="))
                .collect(Collectors.toMap(
                        arr -> arr[0].trim(),
                        arr -> arr[1].trim()));

        String sensorId = values.get("sensorId");
        String value = values.get("value");

        return Measurement.builder()
                .sensorId(sensorId)
                .type(type)
                .value(Double.parseDouble(value)).build();
    }
}
