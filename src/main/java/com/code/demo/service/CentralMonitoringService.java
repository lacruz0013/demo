package com.code.demo.service;

import com.code.demo.model.Measurement;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CentralMonitoringService {

    private final AlarmService alarmService;

    public void process(Measurement measurement) {

        if (measurement.getValue() >
                measurement.getType().getThreshold()) {

            alarmService.raiseAlarm(measurement);
        }
    }
}
