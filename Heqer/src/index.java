/*
Author:Emmanuel Acoltzi Bautista
Date: 15-12-2024
 */

public class index {

    public static void main(String args[]) {
        try {
            new ProcessBuilder("cmd","/c","start http://localhost/Heqer3.3").inheritIO().start().waitFor();

        } catch (Exception E) {
        }
    }
}
