package Ventana;
import java.util.*;

public class Estadisticas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese los números separados por espacios:");
        String input = scanner.nextLine();
        String[] strNumbers = input.split("\\s+");
        double[] numbers = new double[strNumbers.length];

        for (int i = 0; i < strNumbers.length; i++) {
            numbers[i] = Double.parseDouble(strNumbers[i]);
        }

        // Calcular la media
        double media = calcularMedia(numbers);
        System.out.println("La media es: " + media);

        // Calcular la desviación estándar
        double desviacionEstandar = calcularDesviacionEstandar(numbers);
        System.out.println("La desviación estándar es: " + desviacionEstandar);

        // Calcular la moda
        double moda = calcularModa(numbers);
        System.out.println("La moda es: " + moda);

        // Generar el diagrama de tallo y hoja
        generarDiagramaTalloHoja(numbers);
    }

    // Función para calcular la media
    public static double calcularMedia(double[] numbers) {
        double sum = 0;
        for (double num : numbers) {
            sum += num;
        }
        return sum / numbers.length;
    }

    // Función para calcular la desviación estándar
    public static double calcularDesviacionEstandar(double[] numbers) {
        double media = calcularMedia(numbers);
        double sumSquaredDiff = 0;
        for (double num : numbers) {
            sumSquaredDiff += Math.pow(num - media, 2);
        }
        return Math.sqrt(sumSquaredDiff / numbers.length);
    }

    // Función para calcular la moda
    public static double calcularModa(double[] numbers) {
        Map<Double, Integer> frequencyMap = new HashMap<>();
        for (double num : numbers) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        double moda = 0;
        int maxFrequency = 0;
        for (Map.Entry<Double, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() > maxFrequency) {
                moda = entry.getKey();
                maxFrequency = entry.getValue();
            }
        }
        return moda;
    }

    // Función para generar el diagrama de tallo y hoja
    public static void generarDiagramaTalloHoja(double[] numbers) {
        System.out.println("\nDiagrama de Tallo y Hoja:");
        for (double num : numbers) {
            int integerPart = (int) num;
            int decimalPart = (int) ((num - integerPart) * 10);
            System.out.println(integerPart + " | " + decimalPart);
        }
    }
}

