
package com.assignment8.studentgrademanagement.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private final GradeCalculator calculator =
            new GradeCalculator();

    @ParameterizedTest
    @CsvSource({
            "0, F",
            "49, F",
            "50, C",
            "74, C",
            "75, B",
            "89, B",
            "90, A",
            "100, A"
    })
    void testGradeCalculation(int marks, String expectedGrade) {

        String actualGrade = calculator.calculateGrade(marks);

        assertEquals(expectedGrade, actualGrade);
    }

    @Test
    void testNegativeMarks() {

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateGrade(-1)
        );
    }

    @Test
    void testMarksAbove100() {

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateGrade(101)
        );
    }
}