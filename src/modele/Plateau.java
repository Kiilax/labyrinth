package modele;

import java.util.List;
import java.util.Random;

public class Plateau extends Observable {
    private Tuile[][] grille;
    private Tuile tuileSupplementaire;
    

    public Plateau() {
        this.grille = new Tuile[7][7];
        genererPlateauInitial();
    }

    private void genererPlateauInitial() {
        // Ligne 0
        grille[0][0] = new Tuile("T", 0); // Croisement pour J1
        grille[0][1] = new Tuile("droite", 1); // Ligne connectée horizontalement
        grille[0][2] = new Tuile("T", 1); // Croisement vers la droite
        grille[0][3] = new Tuile("droite", 1);
        grille[0][4] = new Tuile("T", 1);
        grille[0][5] = new Tuile("droite", 1);
        grille[0][6] = new Tuile("T", 1); // Croisement pour J3

        // Ligne 1
        grille[1][0] = new Tuile("droite", 0); // Ligne connectée verticalement
        grille[1][1] = new Tuile("angle", 1); // Angle en haut à droite
        grille[1][2] = new Tuile("droite", 1);
        grille[1][3] = new Tuile("droite", 1);
        grille[1][4] = new Tuile("angle", 3); // Angle en bas à gauche
        grille[1][5] = new Tuile("droite", 1);
        grille[1][6] = new Tuile("droite", 0);

        // Ligne 2
        grille[2][0] = new Tuile("T", 2);
        grille[2][1] = new Tuile("droite", 0);
        grille[2][2] = new Tuile("T", 0);
        grille[2][3] = new Tuile("droite", 1);
        grille[2][4] = new Tuile("T", 0);
        grille[2][5] = new Tuile("droite", 0);
        grille[2][6] = new Tuile("T", 2);

        // Ligne 3
        grille[3][0] = new Tuile("droite", 0);
        grille[3][1] = new Tuile("droite", 1);
        grille[3][2] = new Tuile("droite", 1);
        grille[3][3] = new Tuile("droite", 1);
        grille[3][4] = new Tuile("droite", 1);
        grille[3][5] = new Tuile("droite", 1);
        grille[3][6] = new Tuile("droite", 0);

        // Ligne 4
        grille[4][0] = new Tuile("T", 2);
        grille[4][1] = new Tuile("droite", 0);
        grille[4][2] = new Tuile("T", 0);
        grille[4][3] = new Tuile("droite", 1);
        grille[4][4] = new Tuile("T", 0);
        grille[4][5] = new Tuile("droite", 0);
        grille[4][6] = new Tuile("T", 2);

        // Ligne 5
        grille[5][0] = new Tuile("droite", 0);
        grille[5][1] = new Tuile("angle", 2); // Angle en bas à gauche
        grille[5][2] = new Tuile("droite", 1);
        grille[5][3] = new Tuile("droite", 1);
        grille[5][4] = new Tuile("angle", 0); // Angle en haut à droite
        grille[5][5] = new Tuile("droite", 1);
        grille[5][6] = new Tuile("droite", 0);

        // Ligne 6
        grille[6][0] = new Tuile("T", 3); // Croisement pour J2
        grille[6][1] = new Tuile("droite", 1);
        grille[6][2] = new Tuile("T", 3);
        grille[6][3] = new Tuile("droite", 1);
        grille[6][4] = new Tuile("T", 3);
        grille[6][5] = new Tuile("droite", 1);
        grille[6][6] = new Tuile("T", 3); // Croisement pour J4
    
        tuileSupplementaire = new Tuile("angle", 0);
        notifyObservers();
    }
    
    
    
    public Tuile[][] getGrille() {
        return grille;
    }

    public Tuile getTuileSupplementaire() {
        return tuileSupplementaire;
    }

    public void deplacerTuileSupplementaire(int index, boolean estLigne) {
        if (estLigne) {
            if (index % 2 == 0 || estCaseDepartJoueur(index, true)) {
                throw new IllegalArgumentException("Impossible de déplacer cette ligne !");
            }
            pousserTuileSurLigne(index);
        } else {
            if (index % 2 == 0 || estCaseDepartJoueur(index, false)) {
                throw new IllegalArgumentException("Impossible de déplacer cette colonne !");
            }
            pousserTuileSurColonne(index);
        }
        notifyObservers();
    }


    public boolean deplacementValide(int xActuel, int yActuel, int xNouvel, int yNouvel) {
        // Vérification des limites du plateau
        if (xNouvel < 0 || xNouvel >= grille.length || yNouvel < 0 || yNouvel >= grille[0].length) {
            System.out.println("Déplacement invalide : hors limites.");
            return false;
        }
    
        // Vérification si la case cible est adjacente à la case actuelle
        if (Math.abs(xActuel - xNouvel) + Math.abs(yActuel - yNouvel) != 1) {
            System.out.println("Déplacement invalide : case non adjacente.");
            return false;
        }
    
        // Récupération des tuiles actuelle et cible
        Tuile tuileActuelle = grille[xActuel][yActuel];
        Tuile tuileNouvelle = grille[xNouvel][yNouvel];
    
        // Détermination des côtés à vérifier (haut, droite, bas, gauche)
        int coteActuel, coteNouvel;
        if (xNouvel == xActuel - 1 && yNouvel == yActuel) { // Haut
            coteActuel = 0;
            coteNouvel = 2;
        } else if (xNouvel == xActuel + 1 && yNouvel == yActuel) { // Bas
            coteActuel = 2;
            coteNouvel = 0;
        } else if (yNouvel == yActuel - 1) { // Gauche
            coteActuel = 3;
            coteNouvel = 1;
        } else { // Droite
            coteActuel = 1;
            coteNouvel = 3;
        }
    
        // Vérification de la traversabilité sur les deux côtés
        boolean actuelTraversable = tuileActuelle.isTraversable(coteActuel);
        boolean nouvelleTraversable = tuileNouvelle.isTraversable(coteNouvel);
    
        if (!actuelTraversable || !nouvelleTraversable) {
            System.out.println("Déplacement bloqué :");
            System.out.println(" - Tuile actuelle (" + xActuel + "," + yActuel + ") traversable côté " + coteActuel + " ? " + actuelTraversable);
            System.out.println(" - Tuile nouvelle (" + xNouvel + "," + yNouvel + ") traversable côté " + coteNouvel + " ? " + nouvelleTraversable);
            return false;
        }
    
        return true;
    }

    private void pousserTuileSurLigne(int ligne) {
        if (ligne < 0 || ligne >= grille.length) {
            throw new IllegalArgumentException("Ligne invalide.");
        }
    
        Tuile ancienneTuileSupplementaire = tuileSupplementaire;
        tuileSupplementaire = grille[ligne][grille[0].length - 1]; // Dernière tuile devient la tuile supplémentaire
    
        // Décalage vers la droite
        for (int col = grille[0].length - 1; col > 0; col--) {
            grille[ligne][col] = grille[ligne][col - 1];
        }
    
        grille[ligne][0] = ancienneTuileSupplementaire; // Insérer la tuile supplémentaire au début
    }
    
    private void pousserTuileSurColonne(int colonne) {
        if (colonne < 0 || colonne >= grille[0].length) {
            throw new IllegalArgumentException("Colonne invalide.");
        }
    
        Tuile ancienneTuileSupplementaire = tuileSupplementaire;
        tuileSupplementaire = grille[grille.length - 1][colonne]; // Dernière tuile devient la tuile supplémentaire
    
        // Décalage vers le bas
        for (int row = grille.length - 1; row > 0; row--) {
            grille[row][colonne] = grille[row - 1][colonne];
        }
    
        grille[0][colonne] = ancienneTuileSupplementaire; // Insérer la tuile supplémentaire au début
    }

    private boolean estCaseDepartJoueur(int index, boolean estLigne) {
        // Positions de départ des joueurs (indices fixes dans la grille)
        int[][] positionsDepart = {{0, 0}, {0, grille[0].length - 1}, {grille.length - 1, 0}, {grille.length - 1, grille[0].length - 1}};
    
        for (int[] position : positionsDepart) {
            if (estLigne && position[0] == index) {
                return true; // Ligne bloquée
            } else if (!estLigne && position[1] == index) {
                return true; // Colonne bloquée
            }
        }
        return false;
    }

    public void placerTresors(List<String> tresors) {
        Random rand = new Random();
        for (String tresor : tresors) {
            int x = 0, y = 0;
    
            // Recherche d'une case vide pour placer le trésor
            while (grille[x][y].getTresor() != null) {
                x = rand.nextInt(grille.length);
                y = rand.nextInt(grille[0].length);
            }
    
            // Placement du trésor sur une case vide
            grille[x][y].setTresor(tresor);
        }
    }

    
    // Méthode pour récupérer un trésor
    public String recupererTresor(int x, int y) {
        Tuile tuile = grille[x][y];
        String tresor = tuile.getTresor();
        if (tresor != null) {
            tuile.setTresor(null); // Retirer le trésor
        }
        return tresor;
    }
    

}
