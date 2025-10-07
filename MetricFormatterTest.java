import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class MetricFormatterTest {

    private MetricFormatter formatter;

    @BeforeEach
    public void setUp() {
        formatter = new MetricFormatter();
    }

    @Test
    public void testFormatPositiveValue() {
        String result = formatter.format(25.5, "°C");
        assertEquals("Temperatura: 25.50 °C (Sistema Internacional)", result);
    }

    @Test
    public void testFormatNegativeValue() {
        String result = formatter.format(-10.0, "°C");
        assertEquals("Temperatura: -10.00 °C (Sistema Internacional)", result);
    }

    @Test
    public void testFormatZero() {
        String result = formatter.format(0.0, "°C");
        assertEquals("Temperatura: 0.00 °C (Sistema Internacional)", result);
    }
}