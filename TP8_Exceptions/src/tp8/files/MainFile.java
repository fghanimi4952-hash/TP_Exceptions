package tp8.files;

import tp8.util.LoggerUtil;
import java.io.IOException;
import java.util.List;

public class MainFile {
    public static void main(String[] args) {
        try {
            List<Integer> nums = FileReaderUtil.readNumbers("numbers.txt");
            System.out.println("Contenu du fichier : " + nums);
        } 
        catch (IOException e) {
            System.err.println("Erreur d'accès au fichier : " + e.getMessage());
            LoggerUtil.logError("Erreur de lecture fichier", e);
        } 
        catch (NumberFormatException e) {
            System.err.println("Erreur de format : " + e.getMessage());
            LoggerUtil.logError("Erreur de conversion de nombre", e);
        }
    }
}
