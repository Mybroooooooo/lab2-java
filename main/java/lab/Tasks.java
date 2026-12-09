package lab;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Map;

public final class Tasks {
    private static final String LOWERCASE = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String UPPERCASE = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";

    private Tasks() {
    }

    public static double pow(double x, int n) {
        if (n < 1) {
            throw new IllegalArgumentException("Показатель должен быть положительным");
        }
        double result = 1;
        for (int i = 0; i < n; i++) {
            result *= x;
        }
        return result;
    }

    public static long gcd(long a, long b) {
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    public static int minDigit(long x) {
        int smallest = (int) (x % 10);
        while (x >= 10 && smallest != 0) {
            x /= 10;
            int digit = (int) (x % 10);
            if (digit < smallest) {
                smallest = digit;
            }
        }
        return smallest;
    }

    public static BigInteger fibb(int n) {
        if (n < 0 || n > 1000) {
            throw new IllegalArgumentException("Индекс должен быть от 0 до 1000");
        }
        BigInteger current = BigInteger.ZERO;
        BigInteger next = BigInteger.ONE;
        for (int i = 0; i < n; i++) {
            BigInteger sum = current.add(next);
            current = next;
            next = sum;
        }
        return current;
    }

    public static String pluralizeRecords(long n) {
        String prefix = "В результате выполнения запроса ";
        long lastTwo = n % 100;
        long last = n % 10;
        if (lastTwo >= 11 && lastTwo <= 14) {
            return prefix + "было найдено " + n + " записей";
        }
        if (last == 1) {
            return prefix + "была найдена " + n + " запись";
        }
        if (last >= 2 && last <= 4) {
            return prefix + "было найдено " + n + " записи";
        }
        return prefix + "было найдено " + n + " записей";
    }

    public static Map<?, ?>[] getSortedArray(Map<?, ?>[] array, String key) {
        Map<?, ?>[] sorted = array.clone();
        for (int i = 0; i < sorted.length; i++) {
            Map<?, ?> item = sorted[i];
            Object value = item.get(key);
            int position = i;
            // Сдвигаем вправо записи с большим значением ключа.
            while (position > 0 && comesBefore(value, sorted[position - 1].get(key))) {
                sorted[position] = sorted[position - 1];
                position--;
            }
            sorted[position] = item;
        }
        return sorted;
    }

    private static boolean comesBefore(Object first, Object second) {
        if (first instanceof Number left && second instanceof Number right) {
            if (isIntegerType(left) && isIntegerType(right)) {
                return left.longValue() < right.longValue();
            }
            return left.doubleValue() < right.doubleValue();
        }
        if (first instanceof Number || second instanceof Number) {
            return first instanceof Number;
        }
        return ((String) first).compareTo((String) second) < 0;
    }

    private static boolean isIntegerType(Number value) {
        return value instanceof Byte || value instanceof Short
                || value instanceof Integer || value instanceof Long;
    }

    // «эзтыхз фзъзъз», сдвиг 8: «хакуна матата».
    public static String cesar(String str, int shift, String action) {
        if (!"encode".equals(action) && !"decode".equals(action)) {
            throw new IllegalArgumentException("Допустимые действия: encode и decode");
        }
        int size = LOWERCASE.length();
        int offset = (shift % size) * ("encode".equals(action) ? 1 : -1);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char symbol = str.charAt(i);
            String alphabet = UPPERCASE.indexOf(symbol) >= 0 ? UPPERCASE : LOWERCASE;
            int index = alphabet.indexOf(symbol);
            result.append(index < 0 ? symbol : alphabet.charAt((index + offset + size) % size));
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Map<?, ?>[] records = {
                Map.of("name", "Вера", "score", 9),
                Map.of("name", "Анна", "score", 4),
                Map.of("name", "Борис", "score", 7)
        };
        System.out.println("Исходный массив: " + Arrays.toString(records));
        System.out.println("По возрастанию score: " + Arrays.toString(getSortedArray(records, "score")));
        System.out.println("Расшифровка: " + cesar("эзтыхз фзъзъз", 8, "decode"));
    }
}

final class PrimeNumbers {
    private PrimeNumbers() {
    }

    public static boolean isPrime(long n) {
        if (n < 2) {
            return false;
        }
        for (long divisor = 2; divisor <= n / divisor; divisor++) {
            if (n % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
