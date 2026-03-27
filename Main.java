import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int taille = 5;
        Etudiant[] etudiants = new Etudiant[taille];


        System.out.println("========================================");
        System.out.println("   SAISIE DES INFORMATIONS ETUDIANTS   ");
        System.out.println("========================================");

        for (int i = 0; i < taille; i++) {
            System.out.println("\n--- Etudiant " + (i + 1) + " ---");

            System.out.print("Matricule : ");
            String matricule = scanner.nextLine();

            System.out.print("Nom       : ");
            String nom = scanner.nextLine();

            System.out.print("Note 1    : ");
            double note1 = Double.parseDouble(scanner.nextLine());

            System.out.print("Note 2    : ");
            double note2 = Double.parseDouble(scanner.nextLine());

            System.out.print("Note 3    : ");
            double note3 = Double.parseDouble(scanner.nextLine());

            // Création de l'objet Etudiant et stockage dans le tableau
            etudiants[i] = new Etudiant(matricule, nom, note1, note2, note3);
        }

        System.out.println("\n========== LISTE DES ETUDIANTS ==========");
        for (int i = 0; i < taille; i++) {
            etudiants[i].afficherEtudiant();
        }

        double somme = 0;
        for (int i = 0; i < taille; i++) {
            somme += etudiants[i].calculerMoyenne();
        }
        double moyenneGenerale = somme / taille;
        System.out.printf("Moyenne générale de la classe : %.2f%n", moyenneGenerale);

        Etudiant meilleur = etudiants[0];
        for (int i = 1; i < taille; i++) {
            if (etudiants[i].calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = etudiants[i];
            }
        }
        System.out.println("\nMeilleur(e) étudiant(e) : " + meilleur.getNom()
                + " avec une moyenne de " + String.format("%.2f", meilleur.calculerMoyenne()));

        int admis = 0;
        for (int i = 0; i < taille; i++) {
            if (etudiants[i].calculerMoyenne() >= 10) {
                admis++;
            }
        }
        System.out.println("Nombre d'étudiants admis (moyenne >= 10) : " + admis);
        System.out.println("Nombre d'étudiants ajournés               : " + (taille - admis));


        System.out.println("\n====== CLASSEMENT PAR MOYENNE DECROISSANTE ======");
        // On copie le tableau pour ne pas modifier l'ordre d'origine
        Etudiant[] classes = etudiants.clone();

        // Algorithme de tri à bulles (Bubble Sort)
        for (int i = 0; i < taille - 1; i++) {
            for (int j = 0; j < taille - 1 - i; j++) {
                if (classes[j].calculerMoyenne() < classes[j + 1].calculerMoyenne()) {
                    // Échange
                    Etudiant temp = classes[j];
                    classes[j]     = classes[j + 1];
                    classes[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < taille; i++) {
            System.out.println((i + 1) + ". " + classes[i].getNom()
                    + " - Moyenne : " + String.format("%.2f", classes[i].calculerMoyenne()));
        }


        System.out.println("\n====== RECHERCHE PAR MATRICULE ======");
        System.out.print("Entrez le matricule à rechercher : ");
        String recherche = scanner.nextLine();

        boolean trouve = false;
        for (int i = 0; i < taille; i++) {
            if (etudiants[i].getMatricule().equalsIgnoreCase(recherche)) {
                System.out.println("Etudiant trouvé :");
                etudiants[i].afficherEtudiant();
                trouve = true;
                break;
            }
        }
        if (!trouve) {
            System.out.println("Aucun étudiant trouvé avec le matricule : " + recherche);
        }

        System.out.println("\n====== MODIFICATION DES NOTES ======");
        System.out.print("Entrez le matricule de l'étudiant à modifier : ");
        String matriculeModif = scanner.nextLine();

        boolean modifie = false;
        for (int i = 0; i < taille; i++) {
            if (etudiants[i].getMatricule().equalsIgnoreCase(matriculeModif)) {
                System.out.print("Nouvelle Note 1 : ");
                double n1 = Double.parseDouble(scanner.nextLine());
                System.out.print("Nouvelle Note 2 : ");
                double n2 = Double.parseDouble(scanner.nextLine());
                System.out.print("Nouvelle Note 3 : ");
                double n3 = Double.parseDouble(scanner.nextLine());

                etudiants[i].modifierNotes(n1, n2, n3);

                System.out.println("Nouvelles informations :");
                etudiants[i].afficherEtudiant();
                modifie = true;
                break;
            }
        }
        if (!modifie) {
            System.out.println("Aucun étudiant trouvé avec le matricule : " + matriculeModif);
        }

        scanner.close();
        System.out.println("\nFin du programme. Merci !");
    }
}
