public class ImperialFormatter implements OutputFormatter {

    @Override
    public String format(double value, String unit) {
        return String.format("Temperature: %.2f %s (Imperial System)", value, unit);
    }
}