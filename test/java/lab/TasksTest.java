package lab;

import java.math.BigInteger;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TasksTest {
    // Возведение в степень
    @ParameterizedTest
    @CsvSource({
            "3, 1, 3",
            "2, 5, 32",
            "0, 4, 0",
            "-2, 3, -8",
            "-2, 4, 16",
            "0.5, 3, 0.125"
    })
    void powers(double x, int n, double expected) {
        assertEquals(expected, Tasks.pow(x, n));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void rejectsInvalidExponent(int n) {
        assertThrows(IllegalArgumentException.class, () -> Tasks.pow(2, n));
    }

    // Наибольший общий делитель
    @ParameterizedTest
    @CsvSource({
            "54, 24, 6",
            "24, 54, 6",
            "17, 13, 1",
            "9, 9, 9",
            "0, 8, 8",
            "8, 0, 8",
            "0, 0, 0",
            "12, 6, 6"
    })
    void findsGcd(long a, long b, long expected) {
        assertEquals(expected, Tasks.gcd(a, b));
    }

    // Наименьшая цифра
    @ParameterizedTest
    @CsvSource({
            "0, 0",
            "7, 7",
            "456, 4",
            "654, 4",
            "615, 1",
            "908, 0",
            "999, 9",
            "9223372036854775807, 0"
    })
    void findsMinimumDigit(long x, int expected) {
        assertEquals(expected, Tasks.minDigit(x));
    }

    // Числа Фибоначчи
    @ParameterizedTest
    @CsvSource({
            "0, 0",
            "1, 1",
            "2, 1",
            "10, 55",
            "79, 14472334024676221",
            "1000, 43466557686937456435688527675040625802564660517371780402481729089536555417949051890403879840079255169295922593080322634775209689623239873322471161642996440906533187938298969649928516003704476137795166849228875"
    })
    void findsFibonacciNumber(int n, String expected) {
        assertEquals(new BigInteger(expected), Tasks.fibb(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 1001})
    void rejectsInvalidFibonacciIndex(int n) {
        assertThrows(IllegalArgumentException.class, () -> Tasks.fibb(n));
    }

    // Склонение слова «запись»
    @ParameterizedTest
    @CsvSource({
            "1, была найдена, запись",
            "21, была найдена, запись",
            "101, была найдена, запись",
            "121, была найдена, запись",
            "2, было найдено, записи",
            "3, было найдено, записи",
            "4, было найдено, записи",
            "22, было найдено, записи",
            "23, было найдено, записи",
            "24, было найдено, записи",
            "0, было найдено, записей",
            "5, было найдено, записей",
            "6, было найдено, записей",
            "7, было найдено, записей",
            "8, было найдено, записей",
            "9, было найдено, записей",
            "10, было найдено, записей",
            "11, было найдено, записей",
            "12, было найдено, записей",
            "13, было найдено, записей",
            "14, было найдено, записей",
            "15, было найдено, записей",
            "100, было найдено, записей",
            "111, было найдено, записей",
            "112, было найдено, записей",
            "113, было найдено, записей",
            "114, было найдено, записей"
    })
    void pluralizesRecords(long n, String phrase, String noun) {
        assertEquals("В результате выполнения запроса " + phrase + " " + n + " " + noun, Tasks.pluralizeRecords(n));
    }

    // Сортировка массива объектов
    private static final Map<String, Object> ANNA = Map.of("name", "Анна", "score", 1);
    private static final Map<String, Object> BORIS = Map.of("name", "Борис", "score", -2);
    private static final Map<String, Object> VERA = Map.of("name", "Вера", "score", 1);
    private static final Map<String, Object> GLEB = Map.of("name", "Глеб", "score", "0");

    static Stream<Arguments> arrays() {
        var lower = Map.of("score", Long.MAX_VALUE - 1);
        var upper = Map.of("score", Long.MAX_VALUE);
        return Stream.of(
                Arguments.of(List.of(), "score", List.of()),
                Arguments.of(List.of(ANNA), "score", List.of(ANNA)),
                Arguments.of(List.of(VERA, ANNA, BORIS), "score", List.of(BORIS, VERA, ANNA)),
                Arguments.of(List.of(VERA, BORIS, ANNA), "name", List.of(ANNA, BORIS, VERA)),
                Arguments.of(List.of(BORIS, ANNA, VERA), "score", List.of(BORIS, ANNA, VERA)),
                Arguments.of(List.of(GLEB, ANNA, BORIS), "score", List.of(BORIS, ANNA, GLEB)),
                Arguments.of(List.of(Map.of("v", 10), Map.of("v", 2)), "v",
                        List.of(Map.of("v", 2), Map.of("v", 10))),
                Arguments.of(List.of(Map.of("v", "2"), Map.of("v", "10")), "v",
                        List.of(Map.of("v", "10"), Map.of("v", "2"))),
                Arguments.of(List.of(Map.of("v", "аб"), Map.of("v", "а")), "v",
                        List.of(Map.of("v", "а"), Map.of("v", "аб"))),
                Arguments.of(List.of(upper, lower), "score", List.of(lower, upper)),
                Arguments.of(List.of(Map.of("v", 2), Map.of("v", 1.5)), "v",
                        List.of(Map.of("v", 1.5), Map.of("v", 2)))
        );
    }

    @ParameterizedTest
    @MethodSource("arrays")
    void sortsByKey(List<Map<String, Object>> input, String key, List<Map<String, Object>> expected) {
        assertArrayEquals(expected.toArray(new Map<?, ?>[0]),
                Tasks.getSortedArray(input.toArray(new Map<?, ?>[0]), key));
    }

    @Test
    void preservesInputOrderAndObjects() {
        Map<?, ?>[] input = {ANNA, BORIS};
        var result = Tasks.getSortedArray(input, "score");
        assertNotSame(input, result);
        assertArrayEquals(new Map<?, ?>[]{ANNA, BORIS}, input);
        assertSame(BORIS, result[0]);
    }

    // Шифр Цезаря
    @ParameterizedTest
    @CsvSource({
            "'эзтыхз фзъзъз', 8, decode, 'хакуна матата'",
            "'хакуна матата', 8, encode, 'эзтыхз фзъзъз'",
            "'Яя, Её! ABC 123 🙂', 1, encode, 'Аа, Ёж! ABC 123 🙂'",
            "'Аа, Ёж! ABC 123 🙂', 1, decode, 'Яя, Её! ABC 123 🙂'",
            "Аа, -1, encode, Яя",
            "Яя, -1, decode, Аа",
            "Яя, 34, encode, Аа",
            "Аа, 34, decode, Яя",
            "Ёж, 33, encode, Ёж",
            "Ёж, 0, decode, Ёж",
            "'', 8, encode, ''",
            "'Hi! 123', 7, decode, 'Hi! 123'"
    })
    void transformsText(String input, int shift, String action, String expected) {
        assertEquals(expected, Tasks.cesar(input, shift, action));
    }

    @ParameterizedTest
    @ValueSource(strings = {"other", "ENCODE", ""})
    void rejectsUnknownAction(String action) {
        assertThrows(IllegalArgumentException.class, () -> Tasks.cesar("а", 1, action));
    }
}
