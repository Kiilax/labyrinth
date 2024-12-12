package model;

import java.util.*;

public class Jeu {
    private Plateau plateau;
    private final LinkedList<Joueur> joueurs;
    private Stack<Tresor> tresorsJoueurs;

    public Jeu() {
        joueurs = new LinkedList<>();
        createTresors();
        createJoueurs();
        createPlateau();
    }

    private void createTresors() {
        tresorsJoueurs = new Stack<>();
        for (Tresor tresor : Tresor.values()) {
            tresorsJoueurs.push(tresor);
        }
    }

    private void createJoueurs() {
        Position posj4 = new Position(0, 6);
        Stack<Tresor> tresorsJ4 = new Stack<>();
        for (int i = 0; i < 6; i++) {
            tresorsJ4.push(tresorsJoueurs.pop());
        }
        joueurs.push(new Joueur("J4", tresorsJ4, posj4));

        Position posj3 = new Position(6, 6);
        Stack<Tresor> tresorsJ3 = new Stack<>();
        for (int i = 0; i < 6; i++) {
            tresorsJ3.push(tresorsJoueurs.pop());
        }
        joueurs.push(new Joueur("J3", tresorsJ3, posj3));

        Position posj2 = new Position(6, 0);
        Stack<Tresor> tresorsJ2 = new Stack<>();
        for (int i = 0; i < 6; i++) {
            tresorsJ2.push(tresorsJoueurs.pop());
        }
        joueurs.push(new Joueur("J2", tresorsJ2, posj2));

        Position posj1 = new Position(0, 0);
        Stack<Tresor> tresorsJ1 = new Stack<>();
        for (int i = 0; i < 6; i++) {
            tresorsJ1.push(tresorsJoueurs.pop());
        }
        joueurs.push(new Joueur("J1", tresorsJ1, posj1));
    }

    private void createPlateau() {
        Stack<Tresor> tresorsPlateau = new Stack<>();
        for (Tresor tresor : Tresor.values()) {
            tresorsPlateau.push(tresor);
        }
        plateau = new Plateau(tresorsPlateau);
    }

    public void addPlateauObserver(PlateauObserver observer) {
        plateau.addObserver(observer);
    }

    public void addJoueursObserver(JoueurObserver observer) {
        for (Joueur joueur : joueurs) {
            joueur.addObserver(observer);
        }
    }

    public void deplacerLigne(int ligne) {
        plateau.deplacerTuileSupplementaire(ligne, Direction.DROITE);
        for (Joueur joueur : joueurs) {
            if (joueur.getPosition().getY() == ligne) {
                joueur.deplacer(Direction.DROITE);
                System.out.println(
                        "Ligne déplacée, coordonnée du joueur : " + joueur.getNom() + " " + joueur.getPosition().getX()
                                + " "
                                + joueur.getPosition().getY());
            }
        }
    }

    public void deplacerColonne(int colonne) {
        plateau.deplacerTuileSupplementaire(colonne, Direction.BAS);
        for (Joueur joueur : joueurs) {
            if (joueur.getPosition().getX() == colonne) {
                joueur.deplacer(Direction.BAS);
                System.out.println(
                        "Colonne déplacée, coordonnée du joueur : " + joueur.getNom() + " "
                                + joueur.getPosition().getX()
                                + " "
                                + joueur.getPosition().getY());
            }
        }
    }

    public void deplacerJoueurActif(Direction direction) {
        Joueur actif = joueurs.peek();
        Position posJoueur = actif.getPosition();
        Tresor objectifJoueur = actif.getTresorActuel();
        boolean deplacementValide = plateau.deplacementJoueurValide(posJoueur, direction);

        if (deplacementValide) {
            actif.deplacer(direction);
        }

        Tresor tresor = plateau.getTresor(posJoueur);
        if (tresor == objectifJoueur) {
            actif.ramasserTresor();
        }
    }

    public void switchJoueurActif() {
        joueurs.add(joueurs.pop());
    }
}
