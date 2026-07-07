package com.code.demo.model;

import com.code.demo.config.SensorProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TemparatureSensor implements Sensor{

    private final SensorProperties properties;


    @Override
    public String getName() {
        return "temperature";
    }

    @Override
    public int getPort() {
        return properties.getConfigs().get(getName()).getPort();
    }

    @Override
    public double getThreshold() {
        return properties.getConfigs().get(getName()).getThreshold();
    }
}
