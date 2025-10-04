package tp8.util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class LoggerUtil {
    public static void logError(String message, Exception e) {
        try (FileWriter fw = new FileWriter("error.log", true);
             PrintWriter pw = new PrintWriter(fw)) {

            pw.println("=== ERREUR ===");
            pw.println(message);
            e.printStackTrace(pw);
            pw.println("====================\n");

        } catch (IOException ioEx) {
            System.err.println("Erreur lors de l'écriture du log : " + ioEx.getMessage());
        }
    }
}
