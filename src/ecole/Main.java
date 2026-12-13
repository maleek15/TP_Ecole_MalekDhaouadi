
package ecole;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant(
            "Khalil", "dhaouadi", "khalildhaouadi@gmail.com", "E001");

        Etudiant e2 = new Etudiant(
            "malek", "dhaouadi", "malekdhaouadi@gmail.com", "E002");

        e1.ajouterNote(15);
        e1.ajouterNote(17);

        e2.ajouterNote(12);
        e2.ajouterNote(14);

        Enseignant ens1 = new Enseignant(
            "maram", "chatteli", "maram@gmail.com",
            "Informatique", 20);

        Enseignant ens2 = new Enseignant(
            "Ranim", "Chmissi", "ranim@gmail.com",
            "Gestion", 15);

        Personne[] personnes = {e1, e2, ens1, ens2};

        for (Personne p : personnes) {
            System.out.println("--------------------");
            p.afficherInfos();
        }
        Cours cours = new Cours("Programmation Java", ens1);

        cours.ajouterEtudiant(e1);
        cours.ajouterEtudiant(e2);

        System.out.println("\n====================");
        cours.afficherCours();
    }
}
