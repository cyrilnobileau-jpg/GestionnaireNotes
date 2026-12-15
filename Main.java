import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Etudiant> etudiants = new ArrayList<>();
        int choix;

        do {
            afficherMenu();
            while (!scanner.hasNextInt()) {
                System.out.print("Veuillez entrer un nombre valide : ");
                scanner.next();
            }
            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1 -> ajouterEtudiant(scanner, etudiants);
                case 0 -> System.out.println("Fermeture du programme.");
                default -> System.out.println("Option non disponible.");
            }
            System.out.println();
        } while (choix != 0);

        scanner.close();
    }

    private static void afficherMenu() {
        System.out.println("=== GESTIONNAIRE DE NOTES ===");
        System.out.println("1. Ajouter un étudiant");
        System.out.println("0. Quitter");
        System.out.print("Votre choix : ");
    }

    private static void ajouterEtudiant(Scanner scanner, List<Etudiant> etudiants) {
        System.out.print("Nom de l'étudiant : ");
        String nom = scanner.nextLine().trim();
        if (nom.isEmpty()) {
            System.out.println("Le nom ne peut pas être vide.");
            return;
        }
        etudiants.add(new Etudiant(nom));
        System.out.println("Étudiant ajouté avec succès.");
    }
}