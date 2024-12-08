package Controleur;

import java.io.IOException;

import modele.*;
import view.Affichage;
import view.PlateauPanel;

public class Controler {
    private Jeu jeu;
    private PlateauPanel plateau;

    public Controler() {
        jeu = new Jeu();
        plateau = new PlateauPanel(this);
        new Affichage(plateau);

        jeu.addPlateauObserver(plateau);
    }

    public void moveDown(int index) {
        jeu.deplacerColonne(index);
    }

    public void moveUp(int index) {
        jeu.deplacerColonne(index);
    }

    public void moveLeft(int index) {
        jeu.deplacerLigne(index);
    }

    public void moveRight(int index) {
        jeu.deplacerLigne(index);
    }

    public void rotateTuile() {
    }

    public void skipTurn() {
    }

    public void restartGame() {
    }
}
