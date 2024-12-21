package controler;

import model.*;
import view.*;

public class Controler {
    private final Jeu jeu;
    private final PlateauPanel plateau;
    private final JoueurPanel joueur;
    private final Affichage affichage;

    public Controler() {
        jeu = new Jeu();
        plateau = new PlateauPanel(this);
        joueur = new JoueurPanel(this);

        affichage = new Affichage(plateau, joueur);

        jeu.addPlateauObserver(plateau);
        jeu.addJoueursObserverP(plateau);
        jeu.addJoueursObserverJ(joueur);
    }

    public void moveDown(int index) {
        jeu.deplacerColonneBas(index);
    }

    public void moveUp(int index) {
        jeu.deplacerColonneHaut(index);
    }

    public void moveLeft(int index) {
        jeu.deplacerLigneGauche(index);
    }

    public void moveRight(int index) {
        jeu.deplacerLigneDroite(index);
    }

    public void movePlayerUp() {
        jeu.deplacerJoueurActif(Direction.HAUT);
    }

    public void movePlayerDown() {
        jeu.deplacerJoueurActif(Direction.BAS);
    }

    public void movePlayerLeft() {
        jeu.deplacerJoueurActif(Direction.GAUCHE);
    }

    public void movePlayerRight() {
        jeu.deplacerJoueurActif(Direction.DROITE);
    }

    public void rotateTuile() {
        jeu.rotateTuileSupplementaire();
    }

    public void skipTurn() {
        jeu.switchJoueurActif();
    }

    public void closeGame() {
        affichage.dispose();
    }
}
