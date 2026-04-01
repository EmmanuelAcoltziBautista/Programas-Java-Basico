/*
Creado por Emmanuel Acoltzi Bautista
Corro electronico:basedeemma@gmail.com
Fecha de creacion:28/04/2023


 */
package content;

import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class PINTARSENO {
    
    private JPanel PANEL;
    private JTable TABLA;
    DefaultTableModel model = new DefaultTableModel();
    private JScrollPane DESPLAZAR;
    int ancho;
    int alto;
    public static String x = "";
    String Radianes = "";
    String grados = "";
    String seno = "";
    
    public PINTARSENO(JPanel PANEL) {
        this.PANEL = PANEL;
        ancho = PANEL.getWidth();
        alto = PANEL.getHeight();
        this.TABLA = TABLA;
        this.DESPLAZAR = DESPLAZAR;
    }
    
    public void pintar() {//recibo los valores
        Graphics2D G = (Graphics2D) PANEL.getGraphics();
        G.setColor(new Color(0, 0, 0));
        G.fillRect(0, 0, ancho, alto);
        G.setColor(new Color(0, 0, 255));
        G.drawLine(0, alto / 2, ancho, alto / 2);
        G.drawLine(ancho / 2, 0, ancho / 2, alto);
        G.setColor(new Color(255, 0, 0));
        
    }
    
    public void Seno() {
        /*
    IMPORTANTE:
    solo muestro de 0° a 360° grados sexagesimales
    Pi=180°rad
    
         */
        Graphics2D G = (Graphics2D) PANEL.getGraphics();
        G.setColor(new Color(255, 0, 0));

        // Parámetros de la señal
        float sampleRate = 44100; // Frecuencia de muestreo (Hz)
        int duration = 5; // Duración en segundos
        int numSamples = duration * (int) sampleRate;
        double frequency = 440.0; // Frecuencia de la onda (Hz)

        // Crear el buffer de audio
        byte[] audioData = new byte[numSamples * 2]; // PCM 16 bits
        for (int i = 0; i < numSamples; i++) {
            int angle = (int) (2.0 * Math.PI * frequency * i / sampleRate) *2;
            int sample = (int) (Math.sin(angle) * Short.MAX_VALUE);
            
            int x1 = i + ((ancho / 2) - 180);
            
            try {
                
               G.drawLine(x1, (alto / 2) + angle + 5, x1, (alto / 2) + angle);
                
                Thread.sleep(10);
            } catch (Exception E) {
            }
  
        }
    }
    
}
