package ru.gr0550x.math;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


class DistanceCalculatorTest {
    @ParameterizedTest
    @DisplayName("Расстояние между точками")
    @CsvSource({
            "0.0, 0.0, 1.0, 0.0, 1.0",
            "0.0, 0.0, 1.0, 1.0, 1.41",
            "0.0, 0.0, -1.0, 0.0, 1.0"
    })
    void distanceBetweenPointsTest(double x1, double y1,
    double x2, double y2, double expected){
        var actual = DistanceCalculator.distanceBetweenPoints(
                x1, y1, x2, y2);
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Расстояние между точками Исключения")
    void distanceBetweenPointsTestExcept(){
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> DistanceCalculator.distanceBetweenPoints(
                        Double.NaN, 0.0, 0.0, 0.0));
        assertEquals("Not valid", exception.getMessage());
    }
}