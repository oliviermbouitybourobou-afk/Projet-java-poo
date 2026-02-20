public class Note {

    private double devoir;
    private double examen;
    private Matiere matiere;

    public Note(double devoir, double examen, Matiere matiere) {

        if(devoir < 0 || devoir > 20 || examen < 0 || examen > 20){
            throw new IllegalArgumentException("Note invalide (0-20)");
        }

        this.devoir = devoir;
        this.examen = examen;
        this.matiere = matiere;
    }

    public double getDevoir() {
        return devoir;
    }

    public double getExamen() {
        return examen;
    }

    public Matiere getMatiere() {
        return matiere;
    }

    public double getMoyenne() {
        return (examen * 2 + devoir) / 3;
    }
}
