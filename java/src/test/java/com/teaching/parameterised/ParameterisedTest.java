// ============================================================
// ParameterisedTest: data-driven tests with JUnit 5
// ============================================================
// Covers: @ValueSource, @CsvSource, @EnumSource
// Pattern: same test logic, many inputs
// ============================================================
package com.teaching.parameterised;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Month;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

public class ParameterisedTest {

    // ------------------------------------------------------------
    // @ValueSource with ints
    // ------------------------------------------------------------

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 5, 7, 9, 11})
    void testOddNumbers(int number) {
        assertTrue(number % 2 != 0, number + " should be odd");
    }

    // ------------------------------------------------------------
    // @ValueSource with strings
    // ------------------------------------------------------------

    @ParameterizedTest
    @ValueSource(strings = {"hello", "world", "java", "testing"})
    void testStringsAreNotEmpty(String str) {
        assertTrue(str.length() > 0, "String should not be empty");
    }

    // ------------------------------------------------------------
    // @CsvSource with delimiter
    // ------------------------------------------------------------

    @ParameterizedTest
    @CsvSource(value = {
            "hello:5",
            "world:5",
            "java:4",
            "JUnit:5"
    }, delimiter = ':')
    void testStringLength(String input, int expectedLength) {
        assertEquals(expectedLength, input.length());
    }

    @ParameterizedTest
    @CsvSource(value = {
            "test:TEST",
            "hello:HELLO",
            "java:JAVA"
    }, delimiter = ':')
    void testToUpperCase(String input, String expected) {
        assertEquals(expected, input.toUpperCase());
    }

    // ------------------------------------------------------------
    // @EnumSource
    // ------------------------------------------------------------

    @ParameterizedTest
    @EnumSource(value = Month.class, names = {"APRIL", "JUNE", "SEPTEMBER", "NOVEMBER"})
    void testMonthsWith30Days(Month month) {
        final boolean has30Days = month.maxLength() == 30;
        assertTrue(has30Days, month + " should have 30 days");
    }

    @ParameterizedTest
    @EnumSource(value = Month.class, names = {"FEBRUARY"}, mode = EnumSource.Mode.EXCLUDE)
    void testMonthsExcludingFebruary(Month month) {
        assertTrue(month.maxLength() >= 30, month + " should have at least 30 days");
    }
}
