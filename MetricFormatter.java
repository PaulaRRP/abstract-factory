public class MetricFormatter implements OutputFormatter {

    @Override
    public String format(double value, String unit) {
        return String.format("Temperatura: %.2f %s (Sistema Internacional)", value, unit);
    }
}