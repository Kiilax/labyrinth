package controleur;

import modele.Plateau;
import modele.Tuile;

public class DeplacementStandart implements Deplacement {
    @Override
    public boolean peutDeplacer(int x, int y, int direction, Plateau plateau) {
        Tuile[][] grille = plateau.getGrille();
        int newX = x, newY = y;

        switch (direction) {
            case 0 -> {
                // Haut
                newX = x - 1;
                if (newX < 0) return false;
                return grille[x][y].isTraversable(0) && grille[newX][y].isTraversable(2);
            }
            case 1 -> {
                // Droite
                newY = y + 1;
                if (newY >= 7) return false;
                return grille[x][y].isTraversable(1) && grille[x][newY].isTraversable(3);
            }
            case 2 -> {
                // Bas
                newX = x + 1;
                if (newX >= 7) return false;
                return grille[x][y].isTraversable(2) && grille[newX][y].isTraversable(0);
            }
            case 3 -> {
                // Gauche
                newY = y - 1;
                if (newY < 0) return false;
                return grille[x][y].isTraversable(3) && grille[x][newY].isTraversable(1);
            }
            default -> {
                return false;
            }
        }
    }

    @Override
    public boolean peutDeplacer(int x, int y, Plateau plateau) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'peutDeplacer'");
    }
}