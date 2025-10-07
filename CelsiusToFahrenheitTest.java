import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class CelsiusToFahrenheitTest {

    private CelsiusToFahrenheit converter;

    @BeforeEach
    public void setUp() {
        converter = new CelsiusToFahrenheit();
    }

    @Test
    public void testConvertZero() {
        assertEquals(32.0, converter.convert(0), 0.001);
    }

    @Test
    public void testConvertPositive() {
        assertEquals(77.0, converter.convert(25), 0.001);
    }

    @Test
    public void testConvertNegative() {
        assertEquals(-40.0, converter.convert(-40), 0.001);
    }

    @Test
    public void testConvertBoiling() {
        assertEquals(212.0, converter.convert(100), 0.001);
    }

    @Test
    public void testConvertDecimal() {
        assertEquals(97.7, converter.convert(36.5), 0.001);
    }

    @Test
    public void testGetDescription() {
        assertEquals("Celsius to Fahrenheit", converter.getDescription());
    }
}