package controler;

import model.*;
import view.Affichage;
import view.PlateauPanel;

public class Controler {
    private final Jeu jeu;
    private final PlateauPanel plateau;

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

    public void movePlayerUp() {
    }

    public void movePlayerDown() {
    }

    public void movePlayerLeft() {
    }

    public void movePlayerRight() {
    }

    public void rotateTuile() {
    }

    public void skipTurn() {
    }

    public void restartGame() {
    }
}
