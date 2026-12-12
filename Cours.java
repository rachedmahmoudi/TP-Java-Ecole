
package ecole;

import java.util.ArrayList;

public class Cours {

    private String intitule;
    private Enseignant enseignantResponsable;
    private ArrayList<Etudiant> etudiants;

    public Cours(String intitule, Enseignant enseignantResponsable) {

        this.intitule = intitule;
        this.enseignantResponsable = enseignantResponsable;
        this.etudiants = new ArrayList<Etudiant>();
    }

    public void inscrireEtudiant(Etudiant etudiant) {
        etudiants.add(etudiant);
        System.out.println("Etudiant inscrit avec succes ");
    }

    public void afficherMeilleurEtudiant() {
        if (etudiants.isEmpty()) {
            System.out.println("Aucun étudiant inscrit dans ce cours");
            return;
        }
        Etudiant meilleur = etudiants.get(0);
        for (int i = 1; i < etudiants.size(); i++) {
            if (etudiants.get(i).calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = etudiants.get(i);
            }
        }

        System.out.println(" Meilleur étudiant :");

        meilleur.afficherInfos();
    }

    public void afficherCours() {

        System.out.println("Cours : " + intitule);

        System.out.println("Enseignant responsable :");
        enseignantResponsable.afficherInfos();
        System.out.println("Nombre d'étudiants inscrits : " + etudiants.size());
    }
}
