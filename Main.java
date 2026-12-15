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
                case 2 -> ajouterNoteEtudiant(scanner, etudiants);
                case 3 -> afficherTousLesBilans(etudiants);
                case 0 -> System.out.println("Fermeture du programme. À bientôt !");
                default -> System.out.println("Choix invalide, veuillez réessayer.");
            }
            System.out.println();
        } while (choix != 0);

        scanner.close();
    }

    private static void afficherMenu() {
        System.out.println("=== GESTIONNAIRE DE NOTES ===");
        System.out.println("1. Ajouter un étudiant");
        System.out.println("2. Ajouter une note à un étudiant");
        System.out.println("3. Afficher le bilan de tous les étudiants");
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

    private static void ajouterNoteEtudiant(Scanner scanner, List<Etudiant> etudiants) {
        if (etudiants.isEmpty()) {
            System.out.println("Aucun étudiant enregistré pour le moment.");
            return;
        }

        System.out.println("Sélectionnez un étudiant :");
        for (int i = 0; i < etudiants.size(); i++) {
            System.out.println((i + 1) + ". " + etudiants.get(i).getNom());
        }

        System.out.print("Numéro : ");
        while (!scanner.hasNextInt()) {
            System.out.print("Veuillez entrer un numéro valide : ");
            scanner.next();
        }
        int index = scanner.nextInt() - 1;
        scanner.nextLine();

        if (index < 0 || index >= etudiants.size()) {
            System.out.println("Numéro d'étudiant invalide.");
            return;
        }

        System.out.print("Note sur 20 : ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Veuillez entrer une note numérique : ");
            scanner.next();
        }
        double note = scanner.nextDouble();
        scanner.nextLine();

        if (etudiants.get(index).ajouterNote(note)) {
            System.out.println("Note enregistrée.");
        } else {
            System.out.println("La note doit être comprise entre 0 et 20.");
        }
    }

    private static void afficherTousLesBilans(List<Etudiant> etudiants) {
        if (etudiants.isEmpty()) {
            System.out.println("Aucun étudiant à afficher.");
            return;
        }
        for (Etudiant etudiant : etudiants) {
            System.out.println("-----------------------------");
            etudiant.afficherBilan();
        }
    }
}