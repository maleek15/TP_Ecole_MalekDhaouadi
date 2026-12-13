package ecole;

public class Cours {
    private String nom;
    private Enseignant enseignant;
    private Etudiant[] etudiants;
    private int nbEtudiants;

    public Cours(String nom, Enseignant enseignant) {
        this.nom = nom;
        this.enseignant = enseignant;
        this.etudiants = new Etudiant[30];
        this.nbEtudiants = 0;
    }

    public void ajouterEtudiant(Etudiant e) {
        if (nbEtudiants < etudiants.length) {
            etudiants[nbEtudiants] = e;
            nbEtudiants++;
        }
    }

    public void afficherCours() {
        System.out.println("Cours : " + nom);
        System.out.println("Enseignant : " + enseignant.getNom());

        System.out.println("Liste des etudiants :");

        for (int i = 0; i < nbEtudiants; i++) {
            System.out.println(etudiants[i].getNom());
        }
    }
}