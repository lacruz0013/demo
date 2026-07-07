package com.code.demo.service;

import com.code.demo.config.SensorProperties;
import com.code.demo.model.Measurement;
import com.code.demo.model.Sensor;
import com.code.demo.model.TemparatureSensor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CentralMonitoringServiceTest {

    @Mock
    private AlarmService alarmService;

    @Mock
    SensorProperties sensorProperties;

    @InjectMocks
    private CentralMonitoringService service;

    @Test
    void shouldRaiseAlarm() {

        Map<String, SensorProperties.SensorConfig> map = new HashMap<>();

        SensorProperties.SensorConfig config =
                new SensorProperties.SensorConfig();
        config.setThreshold(40);

        map.put("temperature", config);

        when(sensorProperties.getConfigs()).thenReturn(map);

        Sensor sensor = new TemparatureSensor(sensorProperties);

        Measurement measurement =
                new Measurement("t1", sensor, 100.00);

        service.process(measurement);

        verify(alarmService)
                .raiseAlarm(any());
    }

    @Test
    void shouldNotRaiseAlarm() {
        Map<String, SensorProperties.SensorConfig> map = new HashMap<>();
        Sensor sensor = new TemparatureSensor(sensorProperties);

        SensorProperties.SensorConfig config =
                new SensorProperties.SensorConfig();
        config.setThreshold(40);

        map.put("temperature", config);

        when(sensorProperties.getConfigs()).thenReturn(map);

        Measurement measurement =
                new Measurement("t1", sensor, 30.0);

        service.process(measurement);

        verify(alarmService, never()).raiseAlarm(any());
    }

}
