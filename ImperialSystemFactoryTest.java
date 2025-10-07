import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class ImperialSystemFactoryTest {

    private ImperialSystemFactory factory;

    @BeforeEach
    public void setUp() {
        factory = new ImperialSystemFactory();
    }

    @Test
    public void testCreateConverter() {
        Converter converter = factory.createConverter();
        assertNotNull(converter);
        assertTrue(converter instanceof FahrenheitToCelsius);
    }

    @Test
    public void testCreateFormatter() {
        OutputFormatter formatter = factory.createFormatter();
        assertNotNull(formatter);
        assertTrue(formatter instanceof ImperialFormatter);
    }

    @Test
    public void testConverterWorks() {
        Converter converter = factory.createConverter();
        assertEquals(0.0, converter.convert(32), 0.001);
    }

    @Test
    public void testFormatterWorks() {
        OutputFormatter formatter = factory.createFormatter();
        String result = formatter.format(25.0, "°C");
    }

    @Test
    public void testFactoryCreatesConsistentFamily() {
        Converter converter = factory.createConverter();
        OutputFormatter formatter = factory.createFormatter();

        double converted = converter.convert(32);
        String formatted = formatter.format(converted, "°C");

        assertTrue(formatted.contains("0.00"));
    }
}