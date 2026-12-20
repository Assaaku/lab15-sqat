package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    void multiplyByZero() {
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    void multiplyNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    void divideTruncatesNegative() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    void divideByZeroThrows() {
        IllegalArgumentException exception =
            assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));

        assertEquals("0-д хуваах боломжгүй", exception.getMessage());
    }

    @Test
    void divideZeroNumerator() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    void percentBasic() {
        assertEquals(25.0, calc.percentOf(1, 4), 0.001);
    }

    @Test
    void percentZeroDenominator() {
        assertEquals(0.0, calc.percentOf(5, 0), 0.001);
    }

    @Test
    void percentZeroNumerator() {
        assertEquals(0.0, calc.percentOf(0, 5), 0.001);
    }
}
