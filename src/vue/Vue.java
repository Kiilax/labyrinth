package vue;
import modele.*;

public class Vue {

    public Vue() {
        // Le constructeur peut être utilisé pour initialiser l'affichage du jeu.
    }

    public void afficherPlateau(Tuile[][] grille, Joueur[] joueurs) {
        System.out.println("Affichage du Plateau:");

        // Affichage de la grille de jeu
        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[i].length; j++) {
                boolean joueurSurCase = false;

                // Vérifier si un joueur est sur cette case
                for (Joueur joueur : joueurs) {
                    if (joueur.getX() == i && joueur.getY() == j) {
                        System.out.print("   J" + (joueur.getNom().charAt(joueur.getNom().length() - 1)) + "     ");
                        joueurSurCase = true;
                        break;
                    }
                }

                // Si pas de joueur, afficher l'état de la tuile
                if (!joueurSurCase) {
                    System.out.print(grille[i][j].toString() + " ");
                }
            }
            System.out.println();
        }
    }

    public void afficherInfosJoueur(Joueur joueur) {
        System.out.println("\n" + joueur.getNom() + ", c'est à votre tour !");
        System.out.println("Position actuelle : (" + joueur.getX() + ", " + joueur.getY() + ")");
        System.out.println("Trésors restants : " + joueur.getTresors());
    }

    public void afficherTuileSupplementaire(Tuile tuile) {
        System.out.println("Tuile supplémentaire : " + tuile.toString());
    }

    public void afficherMessage(String message) {
        System.out.println(message);
    }
}