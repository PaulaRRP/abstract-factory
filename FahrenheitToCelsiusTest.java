import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class FahrenheitToCelsiusTest {

    private FahrenheitToCelsius converter;

    @BeforeEach
    public void setUp() {
        converter = new FahrenheitToCelsius();
    }

    @Test
    public void testConvertZero() {
        assertEquals(-17.78, converter.convert(0), 0.001);
    }

    @Test
    public void testConvertFreezing() {
        assertEquals(0.0, converter.convert(32), 0.001);
    }

    @Test
    public void testConvertPositive() {
        assertEquals(25.0, converter.convert(77), 0.001);
    }

    @Test
    public void testConvertNegative() {
        assertEquals(-40.0, converter.convert(-40), 0.001);
    }

    @Test
    public void testConvertBoiling() {
        assertEquals(100.0, converter.convert(212), 0.001);
    }

    @Test
    public void testGetDescription() {
        assertEquals("Fahrenheit to Celsius", converter.getDescription());
    }
}