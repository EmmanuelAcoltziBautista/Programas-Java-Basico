/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete;

import java.nio.file.Files;
import java.nio.file.Paths;

public class Voz {

    public static void main(String[] args) {
        try {
            // Leer archivo de texto
            String texto = new String(
                Files.readAllBytes(Paths.get("Introduccion.txt"))
            );

            System.out.println(texto);

            // Convertir texto a voz (español)
            String comando = "espeak -v es -s 150 \"" + texto + "\" --stdout > Introduccion.wav";
            Runtime.getRuntime().exec(new String[]{"/bin/bash", "-c", comando});

            // Reproducir audio
            Runtime.getRuntime().exec("aplay Introduccion.wav");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}