import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class ImperialFormatterTest {

    private ImperialFormatter formatter;

    @BeforeEach
    public void setUp() {
        formatter = new ImperialFormatter();
    }

    @Test
    public void testFormatPositiveValue() {
        String result = formatter.format(77.0, "°F");
        assertEquals("Temperature: 77.00 °F (Imperial System)", result);
    }

    @Test
    public void testFormatNegativeValue() {
        String result = formatter.format(-40.0, "°F");
        assertEquals("Temperature: -40.00 °F (Imperial System)", result);
    }

    @Test
    public void testFormatZero() {
        String result = formatter.format(0.0, "°F");
        assertEquals("Temperature: 0.00 °F (Imperial System)", result);
    }

    @Test
    public void testFormatDecimal() {
        String result = formatter.format(98.6, "°F");
        assertEquals("Temperature: 98.60 °F (Imperial System)", result);
    }
}