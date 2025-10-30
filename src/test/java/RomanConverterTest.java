import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import chnu.edu.kn.bondareva.RomanConverter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RomanConverterTest {

    private RomanConverter converter;

    @BeforeEach
    void setUp() {
        converter = new RomanConverter();
    }

    @Test
    void testSimpleNumber() {
        assertEquals(3, converter.romanToInt("III"));
    }

    @Test
    void testSubtractionCase() {
        assertEquals(4, converter.romanToInt("IV"));
    }

    @Test
    void testComplexSubtractionCase() {
        assertEquals(9, converter.romanToInt("IX"));
    }

    @Test
    void testComplexAddition() {
        assertEquals(27, converter.romanToInt("XXVII"));
    }

    @Test
    void testSubtractionCaseXL() {
        assertEquals(40, converter.romanToInt("XL"));
    }

    @Test
    void testSubtractionCaseXC() {
        assertEquals(90, converter.romanToInt("XC"));
    }

    @Test
    void testSubtractionCaseCD() {
        assertEquals(400, converter.romanToInt("CD"));
    }

    @Test
    void testSubtractionCaseCM() {
        assertEquals(900, converter.romanToInt("CM"));
    }

    @Test
    void testLargeNumber() {
        assertEquals(1994, converter.romanToInt("MCMXCIV"));
    }

    @Test
    void testMaxNumber() {
        assertEquals(3999, converter.romanToInt("MMMCMXCIX"));
    }

    @Test
    void testNullInputThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            converter.romanToInt(null);
        });

        String expectedMessage = "Input cannot be null or empty";
        String actualMessage = exception.getMessage();
        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    void testEmptyInputThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            converter.romanToInt("");
        });
    }

    @Test
    void testInvalidCharacterThrowsException() {
       assertThrows(IllegalArgumentException.class, () -> {
            converter.romanToInt("Z");
        });
    }

    @Test
    void testInvalidCharacterMidStringThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            converter.romanToInt("XXKVI");
        });

        String expectedMessage = "Invalid Roman numeral character: K";
        String actualMessage = exception.getMessage();
        assertEquals(expectedMessage, actualMessage);
    }
}