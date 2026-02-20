import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Classe {

    private String nom;
    private List<Etudiant> etudiants;

    public Classe(String nom) {
        this.nom = nom;
        this.etudiants = new ArrayList<>();
    }

    public void ajouterEtudiant(Etudiant e){
        etudiants.add(e);
    }

    public void calculerMoyennes(){
        for(Etudiant e : etudiants){
            e.calculerMoyenneGenerale();
        }
    }

    public void classerEtudiants(){

        Collections.sort(etudiants, new Comparator<Etudiant>() {
            @Override
            public int compare(Etudiant e1, Etudiant e2) {
                return Double.compare(e2.getMoyenneGenerale(), e1.getMoyenneGenerale());
            }
        });

        int rang = 1;

        for(int i = 0; i < etudiants.size(); i++){

            if(i > 0 &&
                    etudiants.get(i).getMoyenneGenerale() ==
                            etudiants.get(i-1).getMoyenneGenerale()){

                etudiants.get(i).setRang(etudiants.get(i-1).getRang());
            } else {
                etudiants.get(i).setRang(rang);
            }
            rang++;
        }
    }

    public void afficherBulletins(){

        int total = etudiants.size();

        for(Etudiant e : etudiants){
            System.out.println(e.afficherBulletin(total));
        }
    }
}
