package com.code.demo;

import com.code.demo.model.Measurement;
import com.code.demo.model.Sensor;
import com.code.demo.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.concurrent.Executors;

import static com.code.demo.util.Parser.parse;

@Component
@RequiredArgsConstructor
public class Listener {

    private final WarehouseService warehouseService;

    public void start(Sensor sensor) {

        Executors.newSingleThreadExecutor()
                .submit(() -> listen(sensor));
    }

    private void listen(Sensor sensor) {

        try (DatagramSocket socket =
                     new DatagramSocket(sensor.getPort())) {

            byte[] buffer = new byte[1024];

            while (true) {

                DatagramPacket packet =
                        new DatagramPacket(
                                buffer,
                                buffer.length);

                socket.receive(packet);

                String message =
                        new String(
                                packet.getData(),
                                0,
                                packet.getLength());

                Measurement measurement =
                        parse(message, sensor);

                warehouseService
                        .publishMeasurement(
                                measurement);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
