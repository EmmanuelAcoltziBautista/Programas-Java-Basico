package neurologia2;

//import Resources.*;
import javax.swing.*;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.stream.IntStream;
import javax.sound.sampled.*;

public class NeuroRitmoApp extends JFrame {
    private JPanel chartPanel;
    private JSpinner birthDatePicker;
    private JSlider dayOffsetSlider;
    private JTextArea analysisOutput;
    private LocalDate birthDate = LocalDate.now().minusYears(20);

    public NeuroRitmoApp() {
        setTitle("NeuroRitmo - Predicción Neurológica");
        setSize(1000, 700);
     //   setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initUI();
        setLocationRelativeTo(null);
    }

    private void initUI() {
        JPanel control = new JPanel();
        control.setLayout(new FlowLayout());

        control.add(new JLabel("Fecha de nacimiento:"));
        birthDatePicker = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(birthDatePicker, "yyyy-MM-dd");
        birthDatePicker.setEditor(dateEditor);
        control.add(birthDatePicker);

        control.add(new JLabel("Escala días:"));
        dayOffsetSlider = new JSlider(-15, 15, 0);
        dayOffsetSlider.setMajorTickSpacing(5);
        dayOffsetSlider.setPaintTicks(true);
        dayOffsetSlider.setPaintLabels(true);
        dayOffsetSlider.setPreferredSize(new Dimension(300, 50));
        control.add(dayOffsetSlider);

        JButton updateBtn = new JButton("Actualizar Gráfica y Análisis");
        control.add(updateBtn);

        JButton audioBtn = new JButton("Reproducir Sonido");
        control.add(audioBtn);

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

        updateBtn.addActionListener(e -> {
            birthDate = LocalDate.parse(new java.text.SimpleDateFormat("yyyy-MM-dd").format(birthDatePicker.getValue()));
            chartPanel.repaint();
            updateAnalysis();
        });

        dayOffsetSlider.addChangeListener(e -> {
            chartPanel.repaint();
            updateAnalysis();
        });

        audioBtn.addActionListener(e -> playBiorhythmSound());
    }

    private void updateAnalysis() {
        LocalDate currentDate = LocalDate.now().plusDays(dayOffsetSlider.getValue());
        long daysLived = ChronoUnit.DAYS.between(birthDate, currentDate);
        double physical = Math.sin(2 * Math.PI * daysLived / 23);
        double emotional = Math.sin(2 * Math.PI * daysLived / 28);
        double intellectual = Math.sin(2 * Math.PI * daysLived / 33);

        StringBuilder sb = new StringBuilder();
        sb.append("Fecha analizada: ").append(currentDate).append("\n");
        sb.append(String.format("Nivel Físico: %.2f%%\n", physical * 100));
        sb.append(String.format("Nivel Emocional: %.2f%%\n", emotional * 100));
        sb.append(String.format("Nivel Intelectual: %.2f%%\n\n", intellectual * 100));

        sb.append("Físico: ").append(DBManager.obtenerResultadoDesdeBD("fisico")).append("\n\n");
        sb.append("Emocional: ").append(DBManager.obtenerResultadoDesdeBD("emocional")).append("\n\n");
        sb.append("Intelectual: ").append(DBManager.obtenerResultadoDesdeBD("intelectual")).append("\n");

        analysisOutput.setText(sb.toString());
    }

    private void playBiorhythmSound() {
        LocalDate currentDate = LocalDate.now().plusDays(dayOffsetSlider.getValue());
        long daysLived = ChronoUnit.DAYS.between(birthDate, currentDate);

        double physical = Math.sin(2 * Math.PI * daysLived / 23);
        double emotional = Math.sin(2 * Math.PI * daysLived / 28);
        double intellectual = Math.sin(2 * Math.PI * daysLived / 33);

        // Mapear niveles [-1, 1] a frecuencias audibles [300, 1000] Hz
        int baseFreq = 300;
        int maxFreq = 1000;

        int freqPhysical = (int) (baseFreq + ((physical + 1) / 2) * (maxFreq - baseFreq));
        int freqEmotional = (int) (baseFreq + ((emotional + 1) / 2) * (maxFreq - baseFreq));
        int freqIntellectual = (int) (baseFreq + ((intellectual + 1) / 2) * (maxFreq - baseFreq));

        new Thread(() -> {
            try {
                playTone(freqPhysical, 500);
                Thread.sleep(100);
                playTone(freqEmotional, 500);
                Thread.sleep(100);
                playTone(freqIntellectual, 500);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }).start();
    }

    private void playTone(int freq, int duration) throws LineUnavailableException {
        float sampleRate = 44100;
        byte[] buffer = new byte[(int) (duration * sampleRate / 1000)];
        for (int i = 0; i < buffer.length; i++) {
            double angle = 2.0 * Math.PI * i * freq / sampleRate;
            buffer[i] = (byte) (Math.sin(angle) * 127);
        }

        AudioFormat format = new AudioFormat(sampleRate, 8, 1, true, false);
        try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
            line.open(format);
            line.start();
            line.write(buffer, 0, buffer.length);
            line.drain();
            line.stop();
        }
    }

    class ChartPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            int w = getWidth();
            int h = getHeight();
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, w, h);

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

            IntStream.range(0, daysRange).forEach(i -> {
                LocalDate d = baseDate.plusDays(i - daysRange / 2);
                long daysLived = ChronoUnit.DAYS.between(birthDate, d);
                phys[i] = Math.sin(2 * Math.PI * daysLived / 23);
                emo[i] = Math.sin(2 * Math.PI * daysLived / 28);
                intel[i] = Math.sin(2 * Math.PI * daysLived / 33);
            });

            int plotWidth = w - 100;
            for (int i = 1; i < daysRange; i++) {
                int x1 = 50 + (i - 1) * plotWidth / (daysRange - 1);
                int x2 = 50 + i * plotWidth / (daysRange - 1);
                drawCurve(g2, phys, i, x1, x2, centerY, Color.RED);
                drawCurve(g2, emo, i, x1, x2, centerY, Color.BLUE);
                drawCurve(g2, intel, i, x1, x2, centerY, Color.GREEN);
            }

            g2.setColor(Color.RED);
            g2.drawString("Físico", w - 140, 30);
            g2.setColor(Color.BLUE);
            g2.drawString("Emocional", w - 140, 45);
            g2.setColor(Color.GREEN);
            g2.drawString("Intelectual", w - 140, 60);
        }

        private void drawCurve(Graphics2D g2, double[] arr, int i, int x1, int x2, int centerY, Color color) {
            g2.setColor(color);
            int y1 = centerY - (int) (arr[i - 1] * (getHeight() / 2 - 40));
            int y2 = centerY - (int) (arr[i] * (getHeight() / 2 - 40));
            g2.drawLine(x1, y1, x2, y2);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NeuroRitmoApp().setVisible(true));
    }
}
