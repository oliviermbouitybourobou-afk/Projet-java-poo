import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ////////////////////////////// SAISIE CLASSE
        System.out.print("Nom de la classe : ");
        String nomClasse = sc.nextLine();

        Classe classe = new Classe(nomClasse);

        ////////////////////////// SAISIE MATIERES
        System.out.print("Nombre de matières : ");
        int nbMatieres = sc.nextInt();
        sc.nextLine();

        List<Matiere> matieres = new ArrayList<>();

        for(int i=0; i<nbMatieres; i++){

            System.out.println("\nMatière " + (i+1));

            System.out.print("Nom : ");
            String nomMat = sc.nextLine();

            System.out.print("Coefficient : ");
            int coef = sc.nextInt();
            sc.nextLine();

            matieres.add(new Matiere(nomMat, coef));
        }

        ///////////////////// SAISIE ETUDIANTS
        System.out.print("\nNombre d'étudiants : ");
        int nbEtudiants = sc.nextInt();
        sc.nextLine();

        for(int i=0; i<nbEtudiants; i++){

            System.out.println("\nEtudiant " + (i+1));

            System.out.print("Nom : ");
            String nom = sc.nextLine();

            System.out.print("Prénom : ");
            String prenom = sc.nextLine();

            System.out.print("Email : ");
            String email = sc.nextLine();

            System.out.print("Téléphone : ");
            String tel = sc.nextLine();

            System.out.print("Matricule : ");
            String matricule = sc.nextLine();


            Etudiant etudiant = new Etudiant(nom, prenom, email, tel, matricule, nomClasse);

            /////////////// SAISIE NOTES
            for(Matiere m : matieres){

                System.out.println("Notes pour " + m.getNom());

                System.out.print("Note devoir : ");
                double devoir = sc.nextDouble();

                System.out.print("Note examen : ");
                double examen = sc.nextDouble();
                sc.nextLine();

                etudiant.ajouterNote(new Note(devoir, examen, m));
            }

            classe.ajouterEtudiant(etudiant);
        }

        ////////// TRAITEMENT
        classe.calculerMoyennes();
        classe.classerEtudiants();

        //////////// AFFICHAGE BULLETINS
        classe.afficherBulletins();

        sc.close();
    }
}
