import java.util.ArrayList;
import java.util.List;

public class Etudiant extends Personne {

    private String matricule;
    private String nomClasse; // ← classe dynamique
    private List<Note> notes;
    private double moyenneGenerale;
    private int rang;

    public Etudiant(String nom, String prenom, String email,
                    String telephone, String matricule, String nomClasse) {

        super(nom, prenom, email, telephone);
        this.matricule = matricule;
        this.nomClasse = nomClasse;
        this.notes = new ArrayList<>();
    }

    public void ajouterNote(Note note) {
        notes.add(note);
    }

    public void calculerMoyenneGenerale() {

        double somme = 0;
        int sommeCoef = 0;

        for(Note n : notes){
            somme += n.getMoyenne() * n.getMatiere().getCoefficient();
            sommeCoef += n.getMatiere().getCoefficient();
        }

        moyenneGenerale = somme / sommeCoef;
    }

    public double getMoyenneGenerale() {
        return moyenneGenerale;
    }

    public void setRang(int rang) {
        this.rang = rang;
    }

    public int getRang() {
        return rang;
    }

    public String getMention() {
        if(moyenneGenerale >= 14) return "Très Bien";
        if(moyenneGenerale >= 12) return "Bien";
        if(moyenneGenerale >= 10) return "Assez Bien";
        if(moyenneGenerale >= 9) return "Passable";
        return "Ajourné";
    }

    ///////////////////////////// BULLETIN

    public String afficherBulletin(int totalEtudiants) {

        String bulletin = "";

        bulletin += "====================== BULLETIN ======================\n\n";

        bulletin += "Informations étudiant\n";
        bulletin += "------------------------------------------------------\n";
        bulletin += "Nom        : " + getNom() + "\n";
        bulletin += "Prénom     : " + getPrenom() + "\n";
        bulletin += "Matricule  : " + matricule + "\n";
        bulletin += "Email      : " + getEmail() + "\n";
        bulletin += "Téléphone  : " + getTelephone() + "\n";
        bulletin += "Classe     : " + nomClasse + "\n\n"; // ← dynamique ici

        bulletin += "Résultats par matière\n";
        bulletin += "------------------------------------------------------\n";
        bulletin += "Matière            Devoir   Examen   Moyenne   Coef\n";
        bulletin += "------------------------------------------------------\n";

        int totalCoef = 0;

        for(Note n : notes){

            bulletin += String.format("%-18s %-8.2f %-8.2f %-9.2f %-5d\n",
                    n.getMatiere().getNom(),
                    n.getDevoir(),
                    n.getExamen(),
                    n.getMoyenne(),
                    n.getMatiere().getCoefficient());

            totalCoef += n.getMatiere().getCoefficient();
        }

        bulletin += "\nSynthèse\n";
        bulletin += "------------------------------------------------------\n";
        bulletin += "Total Coefficients : " + totalCoef + "\n";
        bulletin += "Moyenne Générale   : " + String.format("%.2f", moyenneGenerale) + "\n";
        bulletin += "Mention            : " + getMention() + "\n";
        bulletin += "Rang               : " + rang + " / " + totalEtudiants + "\n";

        bulletin += "\nDate d'édition : " + java.time.LocalDate.now() + "\n";

        bulletin += "======================================================\n";

        return bulletin;
    }
}
