import java.util.ArrayList;
import java.util.List;

public class Etudiant {
    private String nom;
    private List<Double> notes;

    public Etudiant(String nom) {
        this.nom = nom;
        this.notes = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public boolean ajouterNote(double note) {
        if (note < 0 || note > 20) {
            return false;
        }
        notes.add(note);
        return true;
    }

    public double calculerMoyenne() {
        if (notes.isEmpty()) {
            return 0.0;
        }
        double somme = 0.0;
        for (double note : notes) {
            somme += note;
        }
        return somme / notes.size();
    }

    public String obtenirAppreciation() {
        double moyenne = calculerMoyenne();
        if (notes.isEmpty()) {
            return "Aucune note";
        } else if (moyenne >= 16) {
            return "Très bien";
        } else if (moyenne >= 14) {
            return "Bien";
        } else if (moyenne >= 12) {
            return "Assez bien";
        } else if (moyenne >= 10) {
            return "Passable";
        } else {
            return "Insuffisant";
        }
    }

    public void afficherBilan() {
        System.out.println("Étudiant : " + nom);
        System.out.println("Notes : " + (notes.isEmpty() ? "aucune" : notes));
        System.out.printf("Moyenne : %.2f / 20%n", calculerMoyenne());
        System.out.println("Appréciation : " + obtenirAppreciation());
    }
}