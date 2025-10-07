public interface TemperatureSystemFactory {
    Converter createConverter();
    OutputFormatter createFormatter();
}