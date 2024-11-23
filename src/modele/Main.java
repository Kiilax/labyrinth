package modele;

import java.util.ArrayList;
import java.util.List;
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

        // Assignation des trésors aux joueurs
        List<String> tresors = genererTresors(12); // Par exemple, 12 trésors pour le plateau
        plateau.placerTresors(tresors);

        for (int i = 0; i < joueurs.length; i++) {
            joueurs[i].assignerTresors(tresors.subList(i * 3, (i + 1) * 3)); // Chaque joueur reçoit 3 trésors
        }

        Scanner scanner = new Scanner(System.in);
        boolean partieTerminee = false;

        // Boucle principale du jeu
        while (!partieTerminee) {
            for (Joueur joueur : joueurs) {
                System.out.println("\n" + joueur.getNom() + ", c'est à votre tour !");
                System.out.println("Position actuelle : (" + joueur.getX() + ", " + joueur.getY() + ")");
                afficherPlateau(plateau, joueurs);
                System.out.println("Trésors restants : " + joueur.getTresors());

                boolean finTour = false;
                while (!finTour) {
                    System.out.println("Entrez votre déplacement (haut, bas, gauche, droite) ou 'fin' pour terminer votre tour :");
                    String action = scanner.nextLine().toLowerCase();

                    if (action.equals("fin")) {
                        finTour = true;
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

                        // Vérifier si le joueur collecte un trésor
                        String tresorTrouve = plateau.recupererTresor(nouvelleX, nouvelleY);
                        if (tresorTrouve != null && joueur.getTresors().contains(tresorTrouve)) {
                            joueur.retirerTresor(tresorTrouve);
                            System.out.println("Vous avez trouvé un trésor ! " + tresorTrouve);
                        }

                        System.out.println("Déplacement effectué vers (" + nouvelleX + ", " + nouvelleY + ")");
                        afficherPlateau(plateau, joueurs);
                    } else {
                        System.out.println("Déplacement invalide ! Essayez encore.");
                    }

                    // Vérifier si le joueur a terminé sa quête
                    if (joueur.getTresors().isEmpty()) {
                        System.out.println(joueur.getNom() + " a récupéré tous ses trésors !");
                        partieTerminee = true;
                        break;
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
                        System.out.print("   J" + (joueur.getNom().charAt(joueur.getNom().length() - 1)) + "     ");
                        joueurSurCase = true;
                        break;
                    }
                }

                if (!joueurSurCase) {
                    System.out.print(grille[i][j].toString() + " ");
                }
            }
            System.out.println();
        }
    }

    private static List<String> genererTresors(int nombre) {
        List<String> tresors = new ArrayList<>();
        for (int i = 1; i <= nombre; i++) {
            tresors.add("Trésor " + i);
        }
        return tresors;
    }
}
