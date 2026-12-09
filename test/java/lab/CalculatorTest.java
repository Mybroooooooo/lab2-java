package lab;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @ParameterizedTest
    @CsvSource({"2, 3, 5", "-2, 2, 0", "0, 1.5, 1.5"})
    void adds(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b));
    }

    @ParameterizedTest
    @CsvSource({"5, 3, 2", "3, 5, -2", "-3, -3, 0"})
    void subtracts(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b));
    }

    @ParameterizedTest
    @CsvSource({"2, 3, 6", "-2, 3, -6", "3, 0, 0"})
    void multiplies(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b));
    }

    @ParameterizedTest
    @CsvSource({"6, 3, 2", "-3, 2, -1.5", "0, 4, 0"})
    void divides(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b));
    }

    @Test
    void rejectsDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(1, 0));
    }
}
