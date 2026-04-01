import java.io.*;
import java.util.ArrayList;
import javax.swing.*;
import org.jfree.chart.*;
import org.jfree.chart.plot.*;
import org.jfree.data.xy.*;

public class ECGDFTWithGraph {

    static class DataPoint {
        double time;
        double ecgValue;

        DataPoint(double time, double ecgValue) {
            this.time = time;
            this.ecgValue = ecgValue;
        }
    }

    static class Complex {
        double re, im;

        Complex(double re, double im) {
            this.re = re;
            this.im = im;
        }

        double magnitude() {
            return Math.sqrt(re * re + im * im);
        }
    }

    public static Complex[] dft(double[] signal) {
        int N = signal.length;
        Complex[] result = new Complex[N];

        for (int k = 0; k < N; k++) {
            double sumReal = 0;
            double sumImag = 0;

            for (int n = 0; n < N; n++) {
                double angle = 2 * Math.PI * k * n / N;
                sumReal += signal[n] * Math.cos(-angle);
                sumImag += signal[n] * Math.sin(-angle);
            }

            result[k] = new Complex(sumReal, sumImag);
        }

        return result;
    }

    public static ArrayList<DataPoint> readECGFromCSV(String filePath) {
        ArrayList<DataPoint> dataPoints = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    try {
                        double time = Double.parseDouble(parts[0].trim());
                        double ecgValue = Double.parseDouble(parts[1].trim());
                        dataPoints.add(new DataPoint(time, ecgValue));
                    } catch (NumberFormatException e) {
                        System.err.println("Error al parsear línea: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
        return dataPoints;
    }

    public static void displayECGTimeDomainChart(ArrayList<DataPoint> ecgData) {
        XYSeries series = new XYSeries("Señal ECG");
        
        for (DataPoint point : ecgData) {
            series.add(point.time, point.ecgValue);
        }

        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(series);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Señal ECG en el Dominio del Tiempo",
                "Tiempo (s)",
                "Amplitud (mV)",
                dataset,
                PlotOrientation.VERTICAL,
                true, true, false);

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(800, 400));

        JFrame frame = new JFrame("Gráfico ECG");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(chartPanel);
        frame.pack();
        frame.setVisible(true);
    }

    public static void displayFrequencySpectrumChart(Complex[] spectrum, double fs) {
        XYSeries series = new XYSeries("Espectro de Frecuencia");
        int N = spectrum.length;

        for (int k = 0; k < N / 2; k++) {
            double freq = k * fs / N;
            series.add(freq, spectrum[k].magnitude() / N);
        }

        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(series);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Espectro de Frecuencia de la Señal ECG",
                "Frecuencia (Hz)",
                "Magnitud",
                dataset,
                PlotOrientation.VERTICAL,
                true, true, false);

        // Configurar el rango del eje X para mostrar solo frecuencias positivas
        XYPlot plot = chart.getXYPlot();
        plot.getDomainAxis().setRange(0, fs/2);

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(800, 400));

        JFrame frame = new JFrame("Espectro de Frecuencia");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(chartPanel);
        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        String csvPath = "ecg_data.csv"; // Ruta del archivo CSV
        double fs = 360.0;              // Frecuencia de muestreo en Hz

        // Leer datos del CSV
        ArrayList<DataPoint> ecgData = readECGFromCSV(csvPath);
        if (ecgData.isEmpty()) {
            System.out.println("No se encontraron datos válidos.");
            return;
        }

        // Extraer solo los valores ECG para el análisis
        double[] ecgSignal = new double[ecgData.size()];
        for (int i = 0; i < ecgData.size(); i++) {
            ecgSignal[i] = ecgData.get(i).ecgValue;
        }

        // Calcular DFT
        Complex[] spectrum = dft(ecgSignal);

        // Mostrar gráficos
        SwingUtilities.invokeLater(() -> {
            displayECGTimeDomainChart(ecgData);
            displayFrequencySpectrumChart(spectrum, fs);
        });
    }
}