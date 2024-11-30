package Controleur;

import java.util.Scanner;
import modele.*;
import view.*;

public class controleur {

    private Plateau plateau;
    private Joueur[] joueurs;
    private Affichage vue;
    private Scanner scanner;

    public controleur(Plateau plateau, Joueur[] joueurs, Affichage vue) {
        this.plateau = plateau;
        this.joueurs = joueurs;
        this.vue = vue;
        this.scanner = new Scanner(System.in);
    }

    public void gererTourDeJeu(Joueur joueur) {
        // Affichage des informations du joueur
        vue.afficherInfosJoueur(joueur);

        // Affichage du plateau
        vue.afficherPlateau(plateau.getGrille(), joueurs);

        // Affichage de la tuile supplémentaire
        vue.afficherTuileSupplementaire(plateau.getTuileSupplementaire());

        // Demander au joueur où placer la tuile
        boolean tuilePlacee = false;
        while (!tuilePlacee) {
            System.out.println("Voulez-vous insérer la tuile sur une ligne ou une colonne ? (ligne/colonne) :");
            String choix = scanner.nextLine().toLowerCase();

            if (choix.equals("ligne")) {
                System.out.println("Choisissez une ligne (entre 0 et " + (plateau.getGrille().length - 1) + ") :");
                int ligne = scanner.nextInt();
                scanner.nextLine(); // Consommer la ligne restante

                try {
                    plateau.deplacerTuileSupplementaire(ligne, true);
                    tuilePlacee = true;
                } catch (IllegalArgumentException e) {
                    vue.afficherMessage("Ligne invalide. Essayez encore.");
                }
            } else if (choix.equals("colonne")) {
                System.out.println("Choisissez une colonne (entre 0 et " + (plateau.getGrille()[0].length - 1) + ") :");
                int colonne = scanner.nextInt();
                scanner.nextLine(); // Consommer la ligne restante

                try {
                    plateau.deplacerTuileSupplementaire(colonne, false);
                    tuilePlacee = true;
                } catch (IllegalArgumentException e) {
                    vue.afficherMessage("Colonne invalide. Essayez encore.");
                }
            } else {
                vue.afficherMessage("Choix invalide. Entrez 'ligne' ou 'colonne'.");
            }
        }

        // Demander au joueur de faire un déplacement
        boolean finTour = false;
        while (!finTour) {
            System.out.println(
                    "Entrez votre déplacement (haut, bas, gauche, droite) ou 'fin' pour terminer votre tour :");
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
                    vue.afficherMessage("Commande non reconnue. Essayez encore.");
                    continue;
            }

            // Vérifier si le déplacement est valide
            if (plateau.deplacementValide(joueur.getX(), joueur.getY(), nouvelleX, nouvelleY)) {
                joueur.deplacer(nouvelleX, nouvelleY);

                // Vérifier si le joueur collecte un trésor
                String tresorTrouve = plateau.recupererTresor(nouvelleX, nouvelleY);
                if (tresorTrouve != null && joueur.getTresors().contains(tresorTrouve)) {
                    joueur.retirerTresor(tresorTrouve);
                    vue.afficherMessage("Vous avez trouvé un trésor ! " + tresorTrouve);
                }

                System.out.println("Déplacement effectué vers (" + nouvelleX + ", " + nouvelleY + ")");
                vue.afficherPlateau(plateau.getGrille(), joueurs);
            } else {
                vue.afficherMessage("Déplacement invalide ! Essayez encore.");
            }

            // Vérifier si le joueur a terminé sa quête
            if (joueur.getTresors().isEmpty()) {
                vue.afficherMessage(joueur.getNom() + " a récupéré tous ses trésors !");
                break;
            }
        }
    }
}