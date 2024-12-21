package model;

import java.util.*;

public class Jeu {
    private Plateau plateau;
    private final LinkedList<Joueur> joueurs;
    private Stack<Tresor> tresorsJoueurs;

    private boolean joueurDeplacable;
    private boolean tuilePlacable;

    private ArrayList<JeuObserver> observers = new ArrayList<>();

    public Jeu() {
        this.joueurs = new LinkedList<>();
        this.joueurDeplacable = false;
        this.tuilePlacable = true;
        createTresors();
        createJoueurs();
        createPlateau();
    }

    public void addJeuObserver(JeuObserver observer) {
        observers.add(observer);
    }

    private void notifyFin() {
        for (JeuObserver observer : observers) {
            observer.updateFinDePartie(joueurs.peek());
        }
    }

    private void createTresors() {
        ArrayList<Tresor> tresors = new ArrayList<>();

        for (Tresor tresor : Tresor.values()) {
            tresors.add(tresor);
        }

        Collections.shuffle(tresors);

        tresorsJoueurs = new Stack<>();
        tresorsJoueurs.addAll(tresors);
    }

    private void createJoueurs() {
        Position posj4 = new Position(6, 0);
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

        Position posj2 = new Position(0, 6);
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

    public void addJoueursObserverP(PlateauObserver observer) {
        for (Joueur joueur : joueurs) {
            joueur.addPlateauObserver(observer);
        }
    }

    public void addJoueursObserverJ(JoueurObserver observer) {
        for (Joueur joueur : joueurs) {
            joueur.addJoueursObserver(observer);
        }
        joueurs.peek().notifyJoueurObservers();
    }

    public void deplacerLigneDroite(int ligne) {
        if (tuilePlacable) {
            tuilePlacable = false;
            joueurDeplacable = true;
            plateau.deplacerTuileSupplementaire(ligne, Direction.DROITE);
            for (Joueur joueur : joueurs) {
                if (joueur.getPosition().getLigne() == ligne) {
                    if (joueur.getPosition().getColonne() < 6) {
                        joueur.deplacer(Direction.DROITE);
                    } else {
                        for (int i = 0; i < 6; i++) {
                            joueur.deplacer(Direction.GAUCHE);
                        }
                    }
                }
            }
        }
    }

    public void deplacerLigneGauche(int ligne) {
        if (tuilePlacable) {
            tuilePlacable = false;
            joueurDeplacable = true;
            plateau.deplacerTuileSupplementaire(ligne, Direction.GAUCHE);
            for (Joueur joueur : joueurs) {
                if (joueur.getPosition().getLigne() == ligne) {
                    if (joueur.getPosition().getColonne() > 0) {
                        joueur.deplacer(Direction.GAUCHE);
                    } else {
                        for (int i = 0; i < 6; i++) {
                            joueur.deplacer(Direction.DROITE);
                        }
                    }
                }
            }
        }
    }

    public void deplacerColonneBas(int colonne) {
        if (tuilePlacable) {
            tuilePlacable = false;
            joueurDeplacable = true;
            plateau.deplacerTuileSupplementaire(colonne, Direction.BAS);
            for (Joueur joueur : joueurs) {
                if (joueur.getPosition().getColonne() == colonne) {
                    if (joueur.getPosition().getLigne() < 6) {
                        joueur.deplacer(Direction.BAS);
                    } else {
                        for (int i = 0; i < 6; i++) {
                            joueur.deplacer(Direction.HAUT);
                        }
                    }
                }
            }
        }
    }

    public void deplacerColonneHaut(int colonne) {
        if (tuilePlacable) {
            tuilePlacable = false;
            joueurDeplacable = true;
            plateau.deplacerTuileSupplementaire(colonne, Direction.HAUT);
            for (Joueur joueur : joueurs) {
                if (joueur.getPosition().getColonne() == colonne) {
                    if (joueur.getPosition().getLigne() > 0) {
                        joueur.deplacer(Direction.HAUT);
                    } else {
                        for (int i = 0; i < 6; i++) {
                            joueur.deplacer(Direction.BAS);
                        }
                    }
                }
            }
        }
    }

    public void deplacerJoueurActif(Direction direction) {
        if (joueurDeplacable) {
            Joueur actif = joueurs.peek();
            Position posJoueur = actif.getPosition();
            Tresor objectifJoueur = actif.getTresorActuel();
            boolean deplacementValide = plateau.deplacementJoueurValide(posJoueur, direction);

            if (deplacementValide) {
                actif.deplacer(direction);
            }

            Tresor tresor = plateau.getTresor(posJoueur);
            if (tresor == objectifJoueur && tresor != null) {
                actif.ramasserTresor();
                switchJoueurActif();
            }

            if (isGameOver()) {
                notifyFin();
            }
        }
    }

    public void switchJoueurActif() {
        joueurs.add(joueurs.pop());
        joueurs.peek().notifyJoueurObservers();
        joueurDeplacable = false;
        tuilePlacable = true;
    }

    public void rotateTuileSupplementaire() {
        if (tuilePlacable) {
            plateau.rotateTuileSupplementaire();
        }
    }

    private boolean isGameOver() {
        Joueur joueur = joueurs.peek();

        if (joueur.getTresorsRestants() == 0 && joueur.getPosition().equals(joueur.getPositionInitiale())) {
            return true;
        }
        return false;
    }
}
