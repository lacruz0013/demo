package com.code.demo.service;

import com.code.demo.model.Measurement;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final CentralMonitoringService monitoringService;

    public void publishMeasurement(
            Measurement measurement) {

        monitoringService.process(measurement);
    }
}