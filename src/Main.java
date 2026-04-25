public class Main {

    public static void main(String[] args) {

        // Création de l'objet Compteur
        Compteur compteur = new Compteur();

        // Fichier de test (à la racine du projet)
        String filePath = "TestExercice3.txt";

        // Appel de la méthode de comptage
        int resultat = compteur.compterMots(filePath);

        // Affichage du résultat final
        System.out.println("Nombre total de mots : " + resultat);
    }
}