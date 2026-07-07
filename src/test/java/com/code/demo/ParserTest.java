package com.code.demo;

import com.code.demo.model.Measurement;
import com.code.demo.model.Sensor;
import com.code.demo.util.Parser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class ParserTest {

    @Mock
    Sensor sensor;

    @Test
    void shouldParseValidMessage() {

        Measurement measurement =
                Parser.parse("sensorId=t1;value=25.5", sensor);

        assertNotNull(measurement);
        assertEquals("t1", measurement.getSensorId());
        assertEquals(25.5, measurement.getValue());
        assertSame(sensor, measurement.getType());
    }

    @Test
    void shouldParseValidMessageRegardlessOfOrder() {

        Measurement measurement =
                Parser.parse("value=25.5;sensorId=t1", sensor);

        assertEquals("t1", measurement.getSensorId());
        assertEquals(25.5, measurement.getValue());
        assertSame(sensor, measurement.getType());
    }

    @Test
    void shouldThrowExceptionWhenMessageIsNull() {

        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> Parser.parse(null, sensor));

        assertEquals("Message cannot be null or empty.", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenMessageIsBlank() {
        assertThrows(IllegalArgumentException.class,
                () -> Parser.parse("   ", sensor));
    }

    @Test
    void shouldThrowExceptionWhenValueIsNotNumeric() {
        assertThrows(NumberFormatException.class,
                () -> Parser.parse("sensorId=t1;value=abc", sensor));
    }

}
