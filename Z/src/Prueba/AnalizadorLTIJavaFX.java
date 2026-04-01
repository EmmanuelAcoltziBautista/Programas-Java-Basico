package Prueba;

import javafx.application.Application;
import javafx.stage.*;
import javafx.scene.*;
import javafx.scene.chart.*;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.NumberAxis;

import java.io.*;
import java.util.*;

public class AnalizadorLTIJavaFX extends Application {

    private static final int N = 512;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Button botonSeleccionar = new Button("Seleccionar archivo CSV");

        botonSeleccionar.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Selecciona el archivo CSV de h[n]");
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos CSV", "*.csv"));
            File archivo = fileChooser.showOpenDialog(primaryStage);

            if (archivo != null) {
                List<Double> h = leerCSV(archivo);
                if (h != null) {
                    Complex[] H = calcularDFT(h, N);
                    mostrarGraficas(H);
                }
            }
        });

        VBox root = new VBox(20, botonSeleccionar);
        root.setPadding(new Insets(20));
        Scene scene = new Scene(root, 300, 100);
        primaryStage.setTitle("Análisis LTI con TFDT");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private List<Double> leerCSV(File archivo) {
        List<Double> h = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            boolean primera = true;
            while ((linea = br.readLine()) != null) {
                if (primera) {
                    primera = false;
                    continue; // omitir encabezado
                }
                h.add(Double.parseDouble(linea.trim()));
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
        return h;
    }

    private Complex[] calcularDFT(List<Double> h, int N) {
        Complex[] H = new Complex[N];
        for (int k = 0; k < N; k++) {
            Complex suma = new Complex(0, 0);
            for (int n = 0; n < h.size(); n++) {
                double angulo = -2 * Math.PI * k * n / N;
                Complex w = new Complex(Math.cos(angulo), Math.sin(angulo));
                suma = suma.sumar(w.multiplicar(h.get(n)));
            }
            H[k] = suma;
        }
        return H;
    }

    private void mostrarGraficas(Complex[] H) {
        Stage stage = new Stage();

        LineChart<Number, Number> graficaMagnitud = crearGrafica("Magnitud de H(e^jω)", "|H(e^jω)|");
        LineChart<Number, Number> graficaFase = crearGrafica("Fase de H(e^jω)", "∠H(e^jω) [rad]");

        XYChart.Series<Number, Number> magnitudSerie = new XYChart.Series<>();
        XYChart.Series<Number, Number> faseSerie = new XYChart.Series<>();

        for (int k = 0; k < H.length; k++) {
            double w = 2 * Math.PI * k / H.length;
            magnitudSerie.getData().add(new XYChart.Data<>(w, H[k].magnitud()));
            faseSerie.getData().add(new XYChart.Data<>(w, H[k].fase()));
        }

        graficaMagnitud.getData().add(magnitudSerie);
        graficaFase.getData().add(faseSerie);

        VBox vbox = new VBox(10, graficaMagnitud, graficaFase);
        vbox.setPadding(new Insets(10));
        Scene scene = new Scene(vbox, 800, 600);

        stage.setTitle("Respuesta en Frecuencia");
        stage.setScene(scene);
        stage.show();
    }

    private LineChart<Number, Number> crearGrafica(String titulo, String yLabel) {
        NumberAxis xAxis = new NumberAxis(0, 2 * Math.PI, Math.PI / 4);
        xAxis.setLabel("ω (rad/sample)");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel(yLabel);

        LineChart<Number, Number> chart = new LineChart<>(xAxis, yAxis);
        chart.setTitle(titulo);
        chart.setCreateSymbols(false);
        chart.setAnimated(false);
        chart.setLegendVisible(false);
        return chart;
    }

    public static class Complex {
        double re, im;

        public Complex(double r, double i) {
            this.re = r;
            this.im = i;
        }

        public Complex sumar(Complex b) {
            return new Complex(re + b.re, im + b.im);
        }

        public Complex multiplicar(double escalar) {
            return new Complex(re * escalar, im * escalar);
        }

        public Complex multiplicar(Complex b) {
            return new Complex(re * b.re - im * b.im, re * b.im + im * b.re);
        }

        public double magnitud() {
            return Math.hypot(re, im);
        }

        public double fase() {
            return Math.atan2(im, re);
        }
    }
}
