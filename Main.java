import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Conversor de temperatura (Abstract Factory Pattern) ===");
        System.out.println("Escolha o sistema de medida para conversão:");
        System.out.println("1 - Sistema Internacional (Celsius → Fahrenheit)");
        System.out.println("2 - Sistema Imperial (Fahrenheit → Celsius)");
        System.out.print("Digite sua opção: ");

        int choice = scanner.nextInt();

        TemperatureSystemFactory factory;
        String inputUnit;
        String outputUnit;

        if (choice == 1) {
            factory = new MetricSystemFactory();
            inputUnit = "°C";
            outputUnit = "°F";
        } else if (choice == 2) {
            factory = new ImperialSystemFactory();
            inputUnit = "°F";
            outputUnit = "°C";
        } else {
            System.out.println("Opção invália!");
            scanner.close();
            return;
        }

        Converter converter = factory.createConverter();
        OutputFormatter formatter = factory.createFormatter();

        System.out.println("\nUtilizando: " + converter.getDescription());
        System.out.print("Digite o valor da temperatura para converter: ");
        double value = scanner.nextDouble();

        double result = converter.convert(value);

        System.out.println("\nInput: " + value + inputUnit);
        System.out.println(formatter.format(result, outputUnit));

        scanner.close();
    }
}