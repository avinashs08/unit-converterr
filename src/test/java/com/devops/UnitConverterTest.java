package com.devops;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class UnitConverterTest {

    @Test
    void convertsMetersToKilometers() {
        assertEquals(1.0, UnitConverter.meterToKm(1000), 0.000001);
    }

    @Test
    void convertsKilometersToMeters() {
        assertEquals(2000.0, UnitConverter.kmToMeter(2), 0.000001);
    }

    @Test
    void convertsKilogramsToGrams() {
        assertEquals(5000.0, UnitConverter.kgToGram(5), 0.000001);
    }

    @Test
    void convertsGramsToKilograms() {
        assertEquals(0.5, UnitConverter.gramToKg(500), 0.000001);
    }
}
