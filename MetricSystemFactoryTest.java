import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class MetricSystemFactoryTest {

    private MetricSystemFactory factory;

    @BeforeEach
    public void setUp() {
        factory = new MetricSystemFactory();
    }

    @Test
    public void testCreateConverter() {
        Converter converter = factory.createConverter();
        assertNotNull(converter);
        assertTrue(converter instanceof CelsiusToFahrenheit);
    }

    @Test
    public void testCreateFormatter() {
        OutputFormatter formatter = factory.createFormatter();
        assertNotNull(formatter);
        assertTrue(formatter instanceof MetricFormatter);
    }

    @Test
    public void testConverterWorks() {
        Converter converter = factory.createConverter();
        assertEquals(32.0, converter.convert(0), 0.001);
    }

    @Test
    public void testFormatterWorks() {
        OutputFormatter formatter = factory.createFormatter();
        String result = formatter.format(25.0, "°C");
        assertTrue(result.contains("Sistema Internacional"));
    }

    @Test
    public void testFactoryCreatesConsistentFamily() {
        Converter converter = factory.createConverter();
        OutputFormatter formatter = factory.createFormatter();

        double converted = converter.convert(0);
        String formatted = formatter.format(converted, "°F");

        assertTrue(formatted.contains("32.00"));
        assertTrue(formatted.contains("Sistema Internacional"));
    }
}