public class ImperialSystemFactory implements TemperatureSystemFactory {

    @Override
    public Converter createConverter() {
        return new FahrenheitToCelsius();
    }

    @Override
    public OutputFormatter createFormatter() {
        return new ImperialFormatter();
    }
}