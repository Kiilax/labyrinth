package controleur;

import modele.Plateau;

public interface Deplacement {
    boolean peutDeplacer(int x, int y, Plateau plateau);
}