import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Compteur {

    // Méthode qui compte les mots dans un fichier
    public int compterMots(String filePath) {

        // Variable pour stocker le total des mots
        int totalMots = 0;

        try {

            // Création du fichier
            File file = new File(filePath);

            // Scanner pour lire le fichier
            Scanner scanner = new Scanner(file);

            // Lecture ligne par ligne
            while (scanner.hasNextLine()) {

                // Récupération de la ligne
                String ligne = scanner.nextLine();

                // Découpage de la ligne en mots
                String[] mots = ligne.trim().split(" ");

                // Ajout du nombre de mots de la ligne
                totalMots += mots.length;
            }

            scanner.close();

        } catch (FileNotFoundException e) {

            System.out.println("Fichier introuvable !");
        }

        // Retour du total
        return totalMots;
    }
}