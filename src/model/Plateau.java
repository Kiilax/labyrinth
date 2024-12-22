package model;

import java.util.*;

public class Plateau {
    private final Tuile[][] grille;
    private Tuile tuileSupplementaire;
    private final ArrayList<PlateauObserver> observers = new ArrayList<>();

    /**
     * Constructeur du plateau
     * 
     * @param tresor trésors à placer sur le plateau
     */
    public Plateau(Stack<Tresor> tresor) {
        this.grille = new Tuile[7][7];
        genererPlateauInitial(tresor);
    }

    /**
     * Ajouter un observateur du plateau
     * 
     * @param observer observateur à ajouter
     */
    public void addObserver(PlateauObserver observer) {
        observers.add(observer);
        notifyPlateau();
    }

    /**
     * Notifier les observateurs du plateau
     */
    private void notifyPlateau() {
        for (PlateauObserver observer : observers) {
            observer.updateAllPlateau(grille, tuileSupplementaire);
        }
    }

    /**
     * Notifier les observateurs de la ligne
     * 
     * @param index indice de la ligne
     */
    private void notifyLigne(int index) {
        for (PlateauObserver observer : observers) {
            observer.updateLigne(this.grille, this.tuileSupplementaire, index);
        }
    }

    /**
     * Notifier les observateurs de la colonne
     * 
     * @param index indice de la colonne
     */
    private void notifyColonne(int index) {
        for (PlateauObserver observer : observers) {
            observer.updateColonne(this.grille, this.tuileSupplementaire, index);
        }
    }

    /**
     * Notifier les observateurs de la tuile supplémentaire
     */
    private void notifyTuileSupp() {
        for (PlateauObserver observer : observers) {
            observer.updateTuileSupp(this.tuileSupplementaire);
        }
    }

    /**
     * Générer le plateau initial avec les tuiles et les trésors
     * 
     * @param tresors trésors à placer sur le plateau
     */
    private void genererPlateauInitial(Stack<Tresor> tresors) {
        TuileFactory factory = new TuileFactory();

        for (int ligne = 0; ligne < 7; ligne++) {
            for (int colonne = 0; colonne < 7; colonne++) {
                genererTuile(colonne, ligne, tresors);
            }
        }
        this.tuileSupplementaire = factory.buildTuileT(new Random().nextInt(4));

        if (!tresors.isEmpty()) {
            placerTresorsRestants(tresors);
        }
    }

    /**
     * Générer une tuile à une position donnée
     * Si la position est une tuile spéciale, la tuile est générée en conséquence
     * Sinon, la tuile est générée aléatoirement en fonction du nombre de tuiles
     * 
     * @param colonne
     * @param ligne
     * @param tresor
     */
    public void genererTuile(int colonne, int ligne, Stack<Tresor> tresor) {
        TuileFactory factory = new TuileFactory();

        int tuileLRestante = 16;
        int tuileTRestante = 6;
        int tuileIRestante = 12;

        if (ligne == 0 && colonne == 0) {
            grille[ligne][colonne] = factory.buildTuileAngle(1);
        } else if (ligne == 0 && colonne == 6) {
            grille[ligne][colonne] = factory.buildTuileAngle(2);
        } else if (ligne == 6 && colonne == 0) {
            grille[ligne][colonne] = factory.buildTuileAngle(0);
        } else if (ligne == 6 && colonne == 6) {
            grille[ligne][colonne] = factory.buildTuileAngle(3);
        } else if (ligne == 2 && colonne == 0) {
            grille[ligne][colonne] = factory.buildTuileT(0);
            if (!tresor.isEmpty()) {
                grille[ligne][colonne].setTresor(tresor.pop());
            }
        } else if (ligne == 4 && colonne == 0) {
            grille[ligne][colonne] = factory.buildTuileT(0);
            if (!tresor.isEmpty()) {
                grille[ligne][colonne].setTresor(tresor.pop());
            }
        } else if (ligne == 2 && colonne == 6) {
            grille[ligne][colonne] = factory.buildTuileT(2);
            if (!tresor.isEmpty()) {
                grille[ligne][colonne].setTresor(tresor.pop());
            }
        } else if (ligne == 4 && colonne == 6) {
            grille[ligne][colonne] = factory.buildTuileT(2);
            if (!tresor.isEmpty()) {
                grille[ligne][colonne].setTresor(tresor.pop());
            }
        } else if (ligne == 0 && colonne == 2) {
            grille[ligne][colonne] = factory.buildTuileT(1);
            if (!tresor.isEmpty()) {
                grille[ligne][colonne].setTresor(tresor.pop());
            }
        } else if (ligne == 0 && colonne == 4) {
            grille[ligne][colonne] = factory.buildTuileT(1);
            if (!tresor.isEmpty()) {
                grille[ligne][colonne].setTresor(tresor.pop());
            }
        } else if (ligne == 6 && colonne == 2) {
            grille[ligne][colonne] = factory.buildTuileT(3);
            if (!tresor.isEmpty()) {
                grille[ligne][colonne].setTresor(tresor.pop());
            }
        } else if (ligne == 6 && colonne == 4) {
            grille[ligne][colonne] = factory.buildTuileT(3);
            if (!tresor.isEmpty()) {
                grille[ligne][colonne].setTresor(tresor.pop());
            }
        } else if (ligne == 2 && colonne == 2) {
            grille[ligne][colonne] = factory.buildTuileT(0);
            if (!tresor.isEmpty()) {
                grille[ligne][colonne].setTresor(tresor.pop());
            }
        } else if (ligne == 4 && colonne == 2) {
            grille[ligne][colonne] = factory.buildTuileT(3);
            if (!tresor.isEmpty()) {
                grille[ligne][colonne].setTresor(tresor.pop());
            }
        } else if (ligne == 2 && colonne == 4) {
            grille[ligne][colonne] = factory.buildTuileT(1);
            if (!tresor.isEmpty()) {
                grille[ligne][colonne].setTresor(tresor.pop());
            }
        } else if (ligne == 4 && colonne == 4) {
            grille[ligne][colonne] = factory.buildTuileT(2);
            if (!tresor.isEmpty()) {
                grille[ligne][colonne].setTresor(tresor.pop());
            }
        } else {

            Random random = new Random();
            int tuile = random.nextInt(tuileLRestante + tuileTRestante + tuileIRestante);
            if (tuile < tuileLRestante) {
                grille[ligne][colonne] = factory.buildTuileAngle(random.nextInt(4));
                tuileLRestante--;
            } else if (tuile < tuileLRestante + tuileTRestante) {
                grille[ligne][colonne] = factory.buildTuileT(random.nextInt(4));
                tuileTRestante--;
            } else {
                grille[ligne][colonne] = factory.buildTuileDroite(random.nextInt(2));
                tuileIRestante--;
            }

            if ((new Random().nextInt(2)) == 1 && !tresor.isEmpty()) {
                grille[ligne][colonne].setTresor(tresor.pop());
            }
        }
    }

    /**
     * Placer les trésors restants sur le plateau
     * 
     * @param tresors trésors restants à placer
     */
    private void placerTresorsRestants(Stack<Tresor> tresors) {
        Random random = new Random();
        List<Tuile> tuilesLibres = new ArrayList<>();

        for (int ligne = 0; ligne < 7; ligne++) {
            for (int colonne = 0; colonne < 7; colonne++) {
                if (grille[ligne][colonne].getTresor() == null) {
                    tuilesLibres.add(grille[ligne][colonne]);
                }
            }
        }

        while (!tresors.isEmpty() && !tuilesLibres.isEmpty()) {
            int index = random.nextInt(tuilesLibres.size());
            Tuile tuile = tuilesLibres.remove(index);
            tuile.setTresor(tresors.pop());
        }
    }

    /**
     * Déplacer la tuile supplémentaire sur une ligne ou une colonne
     * 
     * @param index    Indice de la ligne ou de la colonne
     * @param estLigne Vrai si la tuile doit être déplacée sur une ligne, faux pour
     *                 une colonne
     */
    public void deplacerTuileSupplementaire(int index, Direction dircetion) {
        if (index % 2 == 0) {
            throw new IllegalArgumentException("Impossible de déplacer cette ligne !");
        }
        if (dircetion == Direction.DROITE) {
            deplacerLigneDroite(index);
        } else if (dircetion == Direction.GAUCHE) {
            deplacerLigneGauche(index);
        } else if (dircetion == Direction.HAUT) {
            deplacerColonneHaut(index);
        } else if (dircetion == Direction.BAS) {
            deplacerColonneBas(index);
        }
    }

    /**
     * Déplacer un joueur sur le plateau en vérifiant la validité du déplacement
     * 
     * @param actuelle position actuelle du joueur
     * @param nouvelle position cible du joueur
     * @return vrai si le déplacement est valide, faux sinon
     */
    public boolean deplacementJoueurValide(Position actuelle, Direction direction) {

        Position nouvelle = new Position(actuelle.getLigne(), actuelle.getColonne());
        nouvelle.updatePosition(direction);

        if (nouvelle.equals(actuelle)) {
            return false;
        }
        // Récupération des tuiles actuelle et cible
        Tuile tuileActuelle = grille[actuelle.getLigne()][actuelle.getColonne()];
        Tuile tuileNouvelle = grille[nouvelle.getLigne()][nouvelle.getColonne()];

        Direction traversableTuileSuivante = switch (direction) {
            case HAUT -> Direction.BAS;
            case BAS -> Direction.HAUT;
            case GAUCHE -> Direction.DROITE;
            case DROITE -> Direction.GAUCHE;
            default -> null;
        };

        if (!tuileActuelle.isTraversable(direction)) {
            return false;
        }
        if (!tuileNouvelle.isTraversable(traversableTuileSuivante)) {
            return false;
        }
        return true;
    }

    /**
     * Déplacer la ligne de la grille vers la droite
     * 
     * @param ligne ligne de la tuile
     */
    private void deplacerLigneDroite(int ligne) {
        if (ligne < 0 || ligne >= grille.length) {
            throw new IllegalArgumentException("Ligne invalide.");
        }

        Tuile tuileTemp = tuileSupplementaire;
        tuileSupplementaire = grille[ligne][grille[0].length - 1]; // Dernière tuile devient la tuile supplémentaire

        // Décalage vers la droite
        for (int col = grille[0].length - 1; col > 0; col--) {
            grille[ligne][col] = grille[ligne][col - 1];
        }

        grille[ligne][0] = tuileTemp; // Insérer la tuile supplémentaire au début
        notifyLigne(ligne);
    }

    /**
     * Déplacer la ligne de la grille vers la gauche
     * 
     * @param ligne ligne du plateau
     */
    private void deplacerLigneGauche(int ligne) {
        if (ligne < 0 || ligne >= grille.length) {
            throw new IllegalArgumentException("Ligne invalide.");
        }

        Tuile tuileTemp = tuileSupplementaire;
        tuileSupplementaire = grille[ligne][0]; // Dernière tuile devient la tuile supplémentaire

        // Décalage vers la gauche
        for (int col = 0; col < grille[0].length - 1; col++) {
            grille[ligne][col] = grille[ligne][col + 1];
        }

        grille[ligne][grille[0].length - 1] = tuileTemp; // Insérer la tuile supplémentaire à la fin
        notifyLigne(ligne);
    }

    /**
     * Déplacer la colonne de la grille vers le bas
     * 
     * @param colonne colonne du plateau
     */
    private void deplacerColonneBas(int colonne) {
        if (colonne < 0 || colonne >= grille[0].length) {
            throw new IllegalArgumentException("Colonne invalide.");
        }

        Tuile tuileTemp = tuileSupplementaire;
        tuileSupplementaire = grille[grille.length - 1][colonne]; // Dernière tuile devient la tuile supplémentaire

        // Décalage vers le bas
        for (int row = grille.length - 1; row > 0; row--) {
            grille[row][colonne] = grille[row - 1][colonne];
        }

        grille[0][colonne] = tuileTemp; // Insérer la tuile supplémentaire au début
        notifyColonne(colonne);
    }

    /**
     * Déplacer la colonne de la grille vers le haut
     * 
     * @param colonne colonne du plateau
     */
    private void deplacerColonneHaut(int colonne) {
        if (colonne < 0 || colonne >= grille[0].length) {
            throw new IllegalArgumentException("Colonne invalide.");
        }

        Tuile tuileTemp = tuileSupplementaire;
        tuileSupplementaire = grille[0][colonne]; // Dernière tuile devient la tuile supplémentaire

        // Décalage vers le haut
        for (int row = 0; row < grille.length - 1; row++) {
            grille[row][colonne] = grille[row + 1][colonne];
        }

        grille[grille.length - 1][colonne] = tuileTemp; // Insérer la tuile supplémentaire à la fin
        notifyColonne(colonne);
    }

    /**
     * Récupérer le trésor de la tuile à une position donnée
     * 
     * @param position position de la tuile
     * @return le trésor s'il existe, null sinon
     */
    public Tresor getTresor(Position position) {
        return grille[position.getLigne()][position.getColonne()].getTresor();
    }

    /**
     * Tourner la tuile supplémentaire de 90° dans le sens horaire
     */
    public void rotateTuileSupplementaire() {
        tuileSupplementaire.tourner();
        notifyTuileSupp();
    }
}
