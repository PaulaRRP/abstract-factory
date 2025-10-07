public class MetricSystemFactory implements TemperatureSystemFactory {

    @Override
    public Converter createConverter() {
        return new CelsiusToFahrenheit();
    }

    @Override
    public OutputFormatter createFormatter() {
        return new MetricFormatter();
    }
}