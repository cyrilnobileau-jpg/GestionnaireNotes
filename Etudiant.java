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
        return "Non évalué";
    }

    public void afficherBilan() {
        System.out.println("Étudiant : " + nom);
        System.out.println("Notes : " + (notes.isEmpty() ? "aucune" : notes));
        System.out.printf("Moyenne : %.2f / 20%n", calculerMoyenne());
    }
}