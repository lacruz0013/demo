package com.code.demo;

import com.code.demo.model.Sensor;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ListenerRunner implements CommandLineRunner {

    private final Listener udpListener;
    private final List<Sensor> sensors;

    @Override
    public void run(String... args) throws Exception {
        sensors.forEach(udpListener::start);

    }
}
