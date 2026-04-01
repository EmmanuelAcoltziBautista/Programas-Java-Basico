/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package content;
import javax.sound.sampled.*;
import java.io.*;

public class SineWaveGenerator{
    public static void main(String[] args) {
        try {
            // Parámetros de la señal
            float sampleRate = 44100; // Frecuencia de muestreo (Hz)
            int duration = 5; // Duración en segundos
            int numSamples = duration * (int) sampleRate;
            double frequency = 440.0; // Frecuencia de la onda (Hz)
            
            // Crear el buffer de audio
            byte[] audioData = new byte[numSamples * 2]; // PCM 16 bits
            for (int i = 0; i < numSamples; i++) {
                double angle = 2.0 * Math.PI * frequency * i / sampleRate;
                short sample = (short) (Math.sin(angle) * Short.MAX_VALUE);
                
                // Guardar en formato little-endian (16 bits PCM)
                audioData[2 * i] = (byte) (sample & 0xFF);
                audioData[2 * i + 1] = (byte) ((sample >> 8) & 0xFF);
            }

            // Crear formato de audio PCM 16 bits, mono
            AudioFormat format = new AudioFormat(sampleRate, 16, 1, true, false);
            ByteArrayInputStream bais = new ByteArrayInputStream(audioData);
            AudioInputStream audioInputStream = new AudioInputStream(bais, format, numSamples);
            
            // Guardar el archivo WAV
            String root=System.getProperty("user.home");
            File wavFile = new File(root+"//Desktop//signal.wav");
            AudioSystem.write(audioInputStream, AudioFileFormat.Type.WAVE, wavFile);
            System.out.println("Archivo WAV generado: signal.wav");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}