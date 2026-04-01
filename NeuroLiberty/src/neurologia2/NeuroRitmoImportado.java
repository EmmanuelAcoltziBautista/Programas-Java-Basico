/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package neurologia2;


import javax.sound.sampled.*;
import javax.swing.*;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.Graphics2D;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class NeuroRitmoImportado extends JFrame {
    private JPanel chartPanel;
    private JSlider dayOffsetSlider;
    private JTextArea analysisOutput;
    private JButton btnLoadCSV;
    private JComboBox<String> comboPersonas;
    private ArrayList<LocalDate> fechasNacimiento = new ArrayList<>();

    private LocalDate selectedBirthDate = null;

    public NeuroRitmoImportado() {
        setTitle("NeuroRitmo - Predicción Neurológica");
        setSize(1000, 700);
      //  setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initUI();
        setLocationRelativeTo(null);
    }

    private void initUI() {
        JPanel control = new JPanel();
        control.setLayout(new FlowLayout());

        btnLoadCSV = new JButton("Cargar archivo CSV");
        control.add(btnLoadCSV);

        comboPersonas = new JComboBox<>();
        comboPersonas.setPreferredSize(new Dimension(200, 25));
        comboPersonas.setEnabled(false);
        control.add(new JLabel("Seleccionar Persona:"));
        control.add(comboPersonas);

        // Slider de escala (días alrededor de la fecha actual)
        control.add(new JLabel("Escala días:"));
        dayOffsetSlider = new JSlider(-15, 15, 0);
        dayOffsetSlider.setMajorTickSpacing(5);
        dayOffsetSlider.setPaintTicks(true);
        dayOffsetSlider.setPaintLabels(true);
        dayOffsetSlider.setPreferredSize(new Dimension(300, 50));
        dayOffsetSlider.setEnabled(false);
        control.add(dayOffsetSlider);

        JButton updateBtn = new JButton("Actualizar Gráfica y Análisis");
        updateBtn.setEnabled(false);
        control.add(updateBtn);

        add(control, BorderLayout.NORTH);

        chartPanel = new ChartPanel();
        add(chartPanel, BorderLayout.CENTER);

        analysisOutput = new JTextArea(5, 40);
        analysisOutput.setEditable(false);
        analysisOutput.setFont(new Font("SansSerif", Font.PLAIN, 14));
        analysisOutput.setLineWrap(true);
        analysisOutput.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(analysisOutput);
        add(scrollPane, BorderLayout.SOUTH);

        // Listeners
        btnLoadCSV.addActionListener(e -> {
            loadCSV();
        });

        comboPersonas.addActionListener(e -> {
            if (comboPersonas.getSelectedIndex() >= 0) {
                selectedBirthDate = fechasNacimiento.get(comboPersonas.getSelectedIndex());
                dayOffsetSlider.setEnabled(true);
                updateBtn.setEnabled(true);
                chartPanel.repaint();
                updateAnalysisAndSound();
            }
        });

        dayOffsetSlider.addChangeListener(e -> {
            if (selectedBirthDate != null) {
                chartPanel.repaint();
                updateAnalysisAndSound();
            }
        });

        updateBtn.addActionListener(e -> {
            if (selectedBirthDate != null) {
                chartPanel.repaint();
                updateAnalysisAndSound();
            }
        });
    }

    private void loadCSV() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if(result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                fechasNacimiento.clear();
                comboPersonas.removeAllItems();

                String line;
                DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                int fila = 1;
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    // Suponemos CSV simple, primera columna = fecha de nacimiento yyyy-MM-dd
                    String[] parts = line.split(",");
                    if (parts.length > 0) {
                        try {
                            LocalDate fecha = LocalDate.parse(parts[0].trim(), dtf);
                            fechasNacimiento.add(fecha);
                            comboPersonas.addItem("Persona " + fila + " (" + fecha + ")");
                            fila++;
                        } catch (Exception ex) {
                            System.err.println("Error en línea " + fila + ": formato de fecha inválido.");
                        }
                    }
                }

                if (!fechasNacimiento.isEmpty()) {
                    comboPersonas.setEnabled(true);
                    comboPersonas.setSelectedIndex(0);
                    selectedBirthDate = fechasNacimiento.get(0);
                    dayOffsetSlider.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(this, "No se encontraron fechas válidas en el CSV", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error al leer el archivo", "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private void updateAnalysisAndSound() {
        LocalDate currentDate = LocalDate.now().plusDays(dayOffsetSlider.getValue());
        long daysLived = ChronoUnit.DAYS.between(selectedBirthDate, currentDate);
        double physical = Math.sin(2 * Math.PI * daysLived / 23);
        double emotional = Math.sin(2 * Math.PI * daysLived / 28);
        double intellectual = Math.sin(2 * Math.PI * daysLived / 33);

        StringBuilder sb = new StringBuilder();
        sb.append("Fecha analizada: ").append(currentDate).append("\n");
        sb.append(String.format("Nivel Físico: %.2f%%\n", physical * 100));
        sb.append(String.format("Nivel Emocional: %.2f%%\n", emotional * 100));
        sb.append(String.format("Nivel Intelectual: %.2f%%\n\n", intellectual * 100));

        sb.append("Físico: ").append(physical > 0 ? "Buen estado energético" : "Baja energía").append("\n");
        sb.append("Emocional: ").append(emotional > 0 ? "Estabilidad emocional" : "Inestabilidad emocional").append("\n");
        sb.append("Intelectual: ").append(intellectual > 0 ? "Alta capacidad de concentración" : "Disminución de concentración").append("\n");

        analysisOutput.setText(sb.toString());

        // Reproducir audio con los valores actuales en otro hilo para no bloquear UI
        new Thread(() -> {
            try {
                playBiorhythmSounds(physical, emotional, intellectual);
            } catch (LineUnavailableException ex) {
                ex.printStackTrace();
            }
        }).start();
    }

    private void playBiorhythmSounds(double physical, double emotional, double intellectual) throws LineUnavailableException {
        double baseFreqPhysical = 440;
        double baseFreqEmotional = 550;
        double baseFreqIntellectual = 660;

        int toneDurationMs = 300;

        double freqPhys = baseFreqPhysical + physical * 100;
        double freqEmo = baseFreqEmotional + emotional * 100;
        double freqIntel = baseFreqIntellectual + intellectual * 100;

        playTone(freqPhys, toneDurationMs);
        playTone(freqEmo, toneDurationMs);
        playTone(freqIntel, toneDurationMs);
    }

    private void playTone(double freqHz, int durationMs) throws LineUnavailableException {
        float sampleRate = 44100;
        byte[] buf = new byte[(int) (sampleRate * durationMs / 1000)];
        for (int i = 0; i < buf.length; i++) {
            double angle = 2.0 * Math.PI * i * freqHz / sampleRate;
            buf[i] = (byte) (Math.sin(angle) * 127);
        }

        AudioFormat af = new AudioFormat(sampleRate, 8, 1, true, false);
        try (SourceDataLine sdl = AudioSystem.getSourceDataLine(af)) {
            sdl.open(af);
            sdl.start();
            sdl.write(buf, 0, buf.length);
            sdl.drain();
            sdl.stop();
        }
    }

    class ChartPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (selectedBirthDate == null) return;

            Graphics2D g2 = (Graphics2D) g;
            int w = getWidth();
            int h = getHeight();
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, w, h);

            // Ejes
            g2.setColor(Color.WHITE);
            g2.drawLine(50, h / 2, w - 50, h / 2);
            g2.drawLine(50, 20, 50, h - 20);

            int centerY = h / 2;
            int daysRange = 30;
            int offset = dayOffsetSlider.getValue();
            LocalDate baseDate = LocalDate.now().plusDays(offset);

            double[] phys = new double[daysRange];
            double[] emo = new double[daysRange];
            double[] intel = new double[daysRange];
            for (int i = 0; i < daysRange; i++) {
                LocalDate d = baseDate.plusDays(i - daysRange / 2);
                long daysLived = ChronoUnit.DAYS.between(selectedBirthDate, d);
                phys[i] = Math.sin(2 * Math.PI * daysLived / 23);
                emo[i] = Math.sin(2 * Math.PI * daysLived / 28);
                intel[i] = Math.sin(2 * Math.PI * daysLived / 33);
            }

            int plotWidth = w - 100;
            for (int i = 1; i < daysRange; i++) {
                int x1 = 50 + (i - 1) * plotWidth / (daysRange - 1);
                int x2 = 50 + i * plotWidth / (daysRange - 1);
                drawCurve(g2, phys, i, x1, x2, centerY, Color.RED);
                drawCurve(g2, emo, i, x1, x2, centerY, Color.BLUE);
                drawCurve(g2, intel, i, x1, x2, centerY, Color.GREEN);
            }

            // Leyenda
            g2.setColor(Color.RED);
            g2.drawString("Físico", w - 140, 30);
            g2.setColor(Color.BLUE);
            g2.drawString("Emocional", w - 140, 45);
            g2.setColor(Color.GREEN);
            g2.drawString("Intelectual", w - 140, 60);
        }

        private void drawCurve(Graphics2D g2, double[] data, int i, int x1, int x2, int centerY, Color color) {
            g2.setColor(color);
            int y1 = centerY - (int) (data[i - 1] * (getHeight() / 3));
            int y2 = centerY - (int) (data[i] * (getHeight() / 3));
            g2.drawLine(x1, y1, x2, y2);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new NeuroRitmoImportado().setVisible(true);
        });
    }
}
