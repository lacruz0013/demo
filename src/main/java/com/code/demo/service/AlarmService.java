package com.code.demo.service;

import com.code.demo.model.Measurement;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AlarmService {

    public void raiseAlarm(Measurement measurement) {

        log.warn(
                "ALARM: sensor={} type={} value={} threshold={}",
                measurement.getSensorId(),
                measurement.getType().getName(),
                measurement.getValue(),
                measurement.getType().getThreshold()
        );
    }
}
