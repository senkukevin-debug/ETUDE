public class Etudiant {


    private String matricule;
    private String nom;
    private double note1;
    private double note2;
    private double note3;

    public Etudiant(String matricule, String nom, double note1, double note2, double note3) {
        this.matricule = matricule;
        this.nom       = nom;
        this.note1     = note1;
        this.note2     = note2;
        this.note3     = note3;
    }


    public double calculerMoyenne() {
        return (note1 + note2 + note3) / 3.0;
    }


    public String mention() {
        double moyenne = calculerMoyenne();

        if (moyenne >= 16) {
            return "Excellent";
        } else if (moyenne >= 14) {
            return "Très Bien";
        } else if (moyenne >= 12) {
            return "Bien";
        } else if (moyenne >= 10) {
            return "Passable";
        } else {
            return "Ajourné";
        }
    }


    public void afficherEtudiant() {
        System.out.println("Matricule : " + matricule);
        System.out.println("Nom       : " + nom);
        System.out.printf ("Moyenne   : %.2f%n", calculerMoyenne());
        System.out.println("Mention   : " + mention());
        System.out.println("----------------------------------");
    }

    public void modifierNotes(double note1, double note2, double note3) {
        this.note1 = note1;
        this.note2 = note2;
        this.note3 = note3;
        System.out.println("Notes de " + nom + " mises à jour avec succès.");
    }

    public String getMatricule() { return matricule; }
    public String getNom()       { return nom; }
    public double getNote1()     { return note1; }
    public double getNote2()     { return note2; }
    public double getNote3()     { return note3; }
}
