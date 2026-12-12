
package ecole;

public class Main {

    public static void main(String[] args) {
        Etudiant e1 = new Etudiant("Ben Ali", "Ahmed", "ahmed@gmail.com", "E001");
        Etudiant e2 = new Etudiant("Trabelsi", "samir", "samir@gmail.com", "E002");
        e1.ajouterNote(15);
        e1.ajouterNote(17);
        e2.ajouterNote(12);
        e2.ajouterNote(16);
        Enseignant p1 = new Enseignant("Mansouri", "Ali", "ali@gmail.com","Info", 20);
        Enseignant p2 = new Enseignant("Salem", "Omar", "omar@gmail.com","Math", 18);
        Personne[] personnes = {e1, e2, p1, p2};

        // Affichage avec polymorphisme
        for (int i = 0; i < personnes.length; i++) {

            System.out.println("");

            personnes[i].afficherInfos();
        }
     Cours coursJava = new Cours("Programmation Java",(Enseignant) personnes[2]);
     coursJava.inscrireEtudiant((Etudiant) personnes[0]);
     coursJava.inscrireEtudiant((Etudiant) personnes[1]);
     coursJava.afficherCours();
     coursJava.afficherMeilleurEtudiant();

    }
}
