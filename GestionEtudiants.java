import java.util.ArrayList;
import java.util.List;

/**
 * Classe de gestion des étudiants et de leurs notes.
 * Ce fichier contient plusieurs bugs à identifier et corriger.
 */
public class GestionEtudiants {

    private String nom;
    private List<Double> notes;

    public GestionEtudiants(String nom) {
        this.nom = nom;
        this.notes = new ArrayList<>();
    }

    // -------------------------------------------------------
    // Bug #1 : Ajout de note
    // -------------------------------------------------------
    /**
     * Ajoute une note (entre 0 et 20) à la liste.
     */
    public void ajouterNote(double note) {
        if (note > 0 && note <= 20) {   // Bug ici
            notes.add(note);
        } else {
            System.out.println("Note invalide : " + note);
        }
    }

    // -------------------------------------------------------
    // Bug #2 : Calcul de la moyenne
    // -------------------------------------------------------
    /**
     * Calcule et retourne la moyenne des notes.
     */
    public double calculerMoyenne() {
        if (notes.isEmpty()) {
            return 0;
        }
        int somme = 0;              // Bug ici
        for (double note : notes) {
            somme += note;
        }
        return somme / notes.size(); // Bug ici
    }

    // -------------------------------------------------------
    // Bug #3 : Affichage de la meilleure note
    // -------------------------------------------------------
    /**
     * Retourne la meilleure note de l'étudiant.
     */
    public double getMeilleureNote() {
        double max = notes.get(0);
        for (int i = 0; i <= notes.size(); i++) {  // Bug ici
            if (notes.get(i) > max) {
                max = notes.get(i);
            }
        }
        return max;
    }

    // -------------------------------------------------------
    // Bug #4 : Mention selon la moyenne
    // -------------------------------------------------------
    /**
     * Retourne la mention correspondant à la moyenne.
     */
    public String getMention() {
        double moyenne = calculerMoyenne();
        String mention = "";

        if (moyenne >= 16) {
            mention = "Très bien";
        } else if (moyenne >= 14) {
            mention = "Bien";
        } else if (moyenne >= 12) {
            mention = "Assez bien";
        } else if (moyenne >= 10) {
            mention = "Passable";
        } else {
            mention = "Insuffisant";
        }
        return mention;
    }

    // -------------------------------------------------------
    // Bug #5 : Comparaison de noms
    // -------------------------------------------------------
    /**
     * Vérifie si le nom de l'étudiant correspond au nom donné.
     */
    public boolean estMemeEtudiant(String autreNom) {
        return this.nom == autreNom;  // Bug ici
    }

    // -------------------------------------------------------
    // Bug #6 : Affichage du bulletin
    // -------------------------------------------------------
    /**
     * Affiche un bulletin récapitulatif de l'étudiant.
     */
    public void afficherBulletin() {
        System.out.println("===== BULLETIN =====");
        System.out.println("Étudiant : " + nom);
        System.out.println("Notes    : " + notes);
        System.out.println("Moyenne  : " + calculerMoyenne());
        System.out.println("Mention  : " + getMention());

        // Affichage conditionnel selon la mention
        String mention = getMention();
        switch (mention) {
            case "Très bien":
                System.out.println("Félicitations !");
            case "Bien":                              // Bug ici
                System.out.println("Bon travail !");
            case "Assez bien":
                System.out.println("Continuez vos efforts !");
                break;
            case "Passable":
                System.out.println("Des efforts sont nécessaires.");
                break;
            default:
                System.out.println("Un soutien est recommandé.");
        }
        System.out.println("====================");
    }

    // -------------------------------------------------------
    // Méthode principale — point d'entrée du programme
    // -------------------------------------------------------
    public static void main(String[] args) {
        GestionEtudiants etudiant = new GestionEtudiants("Alice Martin");

        etudiant.ajouterNote(0);    // Note limite : doit-elle être acceptée ?
        etudiant.ajouterNote(12.5);
        etudiant.ajouterNote(16);
        etudiant.ajouterNote(9);

        etudiant.afficherBulletin();

        System.out.println("\nVérification nom : " + etudiant.estMemeEtudiant("Alice Martin"));
        System.out.println("Meilleure note   : " + etudiant.getMeilleureNote());
    }
}
