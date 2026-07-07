package com.code.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class Measurement {

    private String sensorId;
    private Sensor type;
    private double value;
}
