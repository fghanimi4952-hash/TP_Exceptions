package tp8.files;

import java.io.*;
import java.util.*;

public class FileReaderUtil {

    /**
     * Lit un fichier texte et renvoie une liste d'entiers.
     * @param path chemin du fichier
     * @return liste des nombres lus
     * @throws IOException si erreur d'accès au fichier
     * @throws NumberFormatException si une ligne n'est pas un entier
     */
    public static List<Integer> readNumbers(String path) throws IOException {
        List<Integer> numbers = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // ignorer les lignes vides ou commentaires
                if (line.trim().isEmpty() || line.startsWith("#")) continue;
                numbers.add(Integer.parseInt(line.trim()));
            }
        }
        return numbers;
    }
}

