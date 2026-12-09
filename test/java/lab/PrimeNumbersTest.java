package lab;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PrimeNumbersTest {
    @ParameterizedTest
    @CsvSource({
            "-7, false",
            "0, false",
            "1, false",
            "2, true",
            "3, true",
            "4, false",
            "49, false",
            "97, true",
            "121, false",
            "2147483647, true"
    })
    void returnsExpectedResult(long n, boolean expected) {
        assertEquals(expected, PrimeNumbers.isPrime(n));
    }
}
