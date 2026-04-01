package content;
import java.io.*;
import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;
import java.util.ArrayList; // Importación específica para evitar ambigüedad

public class ECGVisualizer extends JFrame {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private ArrayList<DataPoint> ecgData; // Usamos ArrayList en lugar de List
    private Complex[] spectrum;
    private double fs = 360.0;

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

    public ECGVisualizer() {
        super("Visualizador ECG");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(WIDTH, HEIGHT);
        setLayout(new GridLayout(2, 1));

        // Leer datos del ECG
        ecgData = readECGFromCSV("src/content/ecg_data.csv");
        if (ecgData.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No se encontraron datos válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Calcular DFT
        double[] ecgSignal = new double[ecgData.size()];
        for (int i = 0; i < ecgData.size(); i++) {
            ecgSignal[i] = ecgData.get(i).ecgValue;
        }
        spectrum = dft(ecgSignal);

        // Crear paneles de gráficos
        add(new ECGPanel());
        add(new SpectrumPanel());

        setVisible(true);
    }

    private Complex[] dft(double[] signal) {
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

    private ArrayList<DataPoint> readECGFromCSV(String filePath) {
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

    class ECGPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Configuración del área de dibujo
            int margin = 50;
            int width = getWidth() - 2 * margin;
            int height = getHeight() - 2 * margin;

            // Dibujar ejes
            g2d.setColor(Color.BLACK);
            g2d.drawLine(margin, margin + height / 2, margin + width, margin + height / 2); // Eje X
            g2d.drawLine(margin, margin, margin, margin + height); // Eje Y

            // Etiquetas de ejes
            g2d.drawString("Tiempo (s)", margin + width - 40, margin + height / 2 + 20);
            g2d.drawString("Amplitud", margin - 10, margin + 10);

            // Escalar datos
            double minTime = ecgData.get(0).time;
            double maxTime = ecgData.get(ecgData.size() - 1).time;
            
            double minECG = Double.MAX_VALUE;
            double maxECG = Double.MIN_VALUE;
            for (DataPoint point : ecgData) {
                if (point.ecgValue < minECG) minECG = point.ecgValue;
                if (point.ecgValue > maxECG) maxECG = point.ecgValue;
            }

            // Dibujar señal ECG
            g2d.setColor(Color.RED);
            for (int i = 0; i < ecgData.size() - 1; i++) {
                DataPoint p1 = ecgData.get(i);
                DataPoint p2 = ecgData.get(i + 1);
                
                int x1 = margin + (int)((p1.time - minTime) / (maxTime - minTime) * width);
                int y1 = margin + height - (int)((p1.ecgValue - minECG) / (maxECG - minECG) * height);
                
                int x2 = margin + (int)((p2.time - minTime) / (maxTime - minTime) * width);
                int y2 = margin + height - (int)((p2.ecgValue - minECG) / (maxECG - minECG) * height);
                
                g2d.drawLine(x1, y1, x2, y2);
            }
        }
    }

    class SpectrumPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Configuración del área de dibujo
            int margin = 50;
            int width = getWidth() - 2 * margin;
            int height = getHeight() - 2 * margin;

            // Dibujar ejes
            g2d.setColor(Color.BLACK);
            g2d.drawLine(margin, margin + height, margin + width, margin + height); // Eje X
            g2d.drawLine(margin, margin, margin, margin + height); // Eje Y

            // Etiquetas de ejes
            g2d.drawString("Frecuencia (Hz)", margin + width - 60, margin + height + 20);
            g2d.drawString("Magnitud", margin - 10, margin + 10);

            // Escalar datos
            double maxFreq = fs / 2;
            double maxMag = 0;
            int N = spectrum.length;
            for (int k = 0; k < N / 2; k++) {
                double mag = spectrum[k].magnitude() / N;
                if (mag > maxMag) maxMag = mag;
            }

            // Dibujar espectro de frecuencia
            g2d.setColor(Color.BLUE);
            for (int k = 0; k < N / 2; k++) {
                double freq = k * fs / N;
                double mag = spectrum[k].magnitude() / N;
                
                int x = margin + (int)((freq / maxFreq) * width);
                int barHeight = (int)((mag / maxMag) * height);
                
                g2d.fillRect(x, margin + height - barHeight, 4, barHeight);
                
                // Etiquetas de frecuencia cada 50 Hz
                if (k % 50 == 0) {
                    g2d.setColor(Color.BLACK);
                    g2d.drawString(String.format("%.0f", freq), x - 10, margin + height + 15);
                    g2d.setColor(Color.BLUE);
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ECGVisualizer());
    }
}