package modele;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Initialisation du plateau et des joueurs
        Plateau plateau = new Plateau();

        Joueur[] joueurs = {
            new Joueur("Joueur 1", 0, 0),
            new Joueur("Joueur 2", 6, 0),
            new Joueur("Joueur 3", 0, 6),
            new Joueur("Joueur 4", 6, 6)
        };

        Scanner scanner = new Scanner(System.in);
        boolean partieTerminee = false;

        // Boucle principale du jeu
        while (!partieTerminee) {
            for (Joueur joueur : joueurs) {
                System.out.println("\n" + joueur.getNom() + ", c'est à votre tour !");
                System.out.println("Position actuelle : (" + joueur.getX() + ", " + joueur.getY() + ")");
                afficherPlateau(plateau, joueurs);

                boolean deplacementValide = false;
                while (!deplacementValide) {
                    System.out.println("Entrez votre déplacement (haut, bas, gauche, droite) ou 'fin' pour terminer la partie :");
                    String action = scanner.nextLine().toLowerCase();

                    if (action.equals("fin")) {
                        partieTerminee = true;
                        break;
                    }

                    int nouvelleX = joueur.getX();
                    int nouvelleY = joueur.getY();

                    switch (action) {
                        case "haut":
                            nouvelleX -= 1;
                            break;
                        case "bas":
                            nouvelleX += 1;
                            break;
                        case "gauche":
                            nouvelleY -= 1;
                            break;
                        case "droite":
                            nouvelleY += 1;
                            break;
                        default:
                            System.out.println("Commande non reconnue. Essayez encore.");
                            continue;
                    }

                    // Vérifier si le déplacement est valide
                    if (plateau.deplacementValide(joueur.getX(), joueur.getY(), nouvelleX, nouvelleY)) {
                        joueur.deplacer(nouvelleX, nouvelleY);
                        deplacementValide = true;
                        System.out.println("Déplacement effectué vers (" + nouvelleX + ", " + nouvelleY + ")");
                    } else {
                        System.out.println("Déplacement invalide ! Essayez encore.");
                    }
                }

                if (partieTerminee) {
                    break;
                }
            }
        }

        scanner.close();
        System.out.println("\nPartie terminée ! Merci d'avoir joué !");
    }

    private static void afficherPlateau(Plateau plateau, Joueur[] joueurs) {
        Tuile[][] grille = plateau.getGrille();

        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[i].length; j++) {
                boolean joueurSurCase = false;

                for (Joueur joueur : joueurs) {
                    if (joueur.getX() == i && joueur.getY() == j) {
                        System.out.print("J" + (joueur.getNom().charAt(joueur.getNom().length() - 1)) + " ");
                        joueurSurCase = true;
                        break;
                    }
                }

                if (!joueurSurCase) {
                    System.out.print(grille[i][j].getType().charAt(0) + " ");
                }
            }
            System.out.println();
        }
    }
}
