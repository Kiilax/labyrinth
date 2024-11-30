package modele;

import java.util.*;

public class Plateau {
    private Tuile[][] grille;
    private Tuile tuileSupplementaire;
    private ArrayList<PlateauObserver> observers = new ArrayList<>();

    public Plateau(List<Tresor> tresor) {
        this.grille = new Tuile[7][7];
        genererPlateauInitial(tresor);
    }

    public void addObserver(PlateauObserver observer) {
        observers.add(observer);
        notifyPlateauInit();
    }

    private void notifyPlateauInit() {
        for (PlateauObserver observer : observers) {
            observer.updatePlateau(grille, tuileSupplementaire);
        }
    }

    private void genererPlateauInitial(List<Tresor> listeTresors) {
        // Créer une liste de positions disponibles sur le plateau
        List<int[]> positionsDisponibles = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                positionsDisponibles.add(new int[] { i, j });
            }
        }

        // Mélanger les positions disponibles
        Collections.shuffle(positionsDisponibles);

        // Mélanger la liste des trésors pour une attribution aléatoire
        List<Tresor> tresorsMelanges = new ArrayList<>(listeTresors);
        Collections.shuffle(tresorsMelanges);
        Iterator<Tresor> tresorIterator = tresorsMelanges.iterator();
        TuileFactory factory = new TuileFactory();
        // Initialiser le plateau avec les tuiles et attribuer les trésors
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                String type;
                if ((i == 0 && j == 0) || (i == 0 && j == 6) || (i == 6 && j == 0) || (i == 6 && j == 6)) {
                    type = "T"; // Coins fixes
                } else if (i % 2 == 0 && j % 2 == 0) {
                    type = "T"; // Croisements internes
                } else if (i % 2 == 0 || j % 2 == 0) {
                    type = "droite"; // Lignes droites
                } else {
                    type = "angle"; // Angles
                }

                // Déterminer le trésor (s'il en reste)
                Tresor tresor = null;
                if (tresorIterator.hasNext()) {
                    tresor = tresorIterator.next();
                }

                // Créer la tuile avec ou sans trésor
                Tuile tuile;
                if (type.equals("T")) {
                    tuile = factory.buildTuileT(tresor, new Random().nextInt(4)); // Orientation aléatoire
                } else if (type.equals("angle")) {
                    tuile = factory.buildTuileAngle(tresor, new Random().nextInt(4)); // Orientation aléatoire
                } else {
                    tuile = factory.buildTuileDroite(tresor, new Random().nextInt(2)); // Orientation aléatoire
                }

                // Ajouter la tuile au plateau
                grille[i][j] = tuile;
            }
        }

        // Créer la tuile supplémentaire sans trésor
        this.tuileSupplementaire = factory.buildTuileT(null, new Random().nextInt(4));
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
    }

    public boolean deplacementValide(Position actuelle, Position nouvelle) {
        // Vérification des limites du plateau
        if (nouvelle.getX() < 0 || nouvelle.getX() >= grille.length || nouvelle.getY() < 0
                || nouvelle.getY() >= grille[0].length) {
            System.out.println("Déplacement invalide : hors limites.");
            return false;
        }

        // Vérification si la case cible est adjacente à la case actuelle
        if (Math.abs(actuelle.getX() - nouvelle.getX()) + Math.abs(actuelle.getY() - nouvelle.getY()) != 1) {
            System.out.println("Déplacement invalide : case non adjacente.");
            return false;
        }

        // Récupération des tuiles actuelle et cible
        Tuile tuileActuelle = grille[actuelle.getX()][actuelle.getY()];
        Tuile tuileNouvelle = grille[nouvelle.getX()][nouvelle.getY()];

        // Détermination des directions à vérifier (haut, droite, bas, gauche)
        Direction directionActuelle = null;
        Direction directionNouvelle = null;

        if (nouvelle.getX() == actuelle.getX() - 1 && nouvelle.getY() == actuelle.getY()) { // Haut
            directionActuelle = Direction.HAUT;
            directionNouvelle = Direction.BAS;
        } else if (nouvelle.getX() == actuelle.getX() + 1 && nouvelle.getY() == actuelle.getY()) { // BAS
            directionActuelle = Direction.BAS;
            directionNouvelle = Direction.HAUT;
        } else if (nouvelle.getY() == actuelle.getY() - 1) { // Gauche
            directionActuelle = Direction.GAUCHE;
            directionNouvelle = Direction.DROITE;
        } else if (nouvelle.getY() == actuelle.getY() + 1) { // DROITE
            directionActuelle = Direction.DROITE;
            directionNouvelle = Direction.GAUCHE;
        }

        // Vérification de la traversabilité sur les deux côtés
        boolean actuelTraversable = tuileActuelle.isTraversable(directionActuelle);
        boolean nouvelleTraversable = tuileNouvelle.isTraversable(directionNouvelle);

        if (!actuelTraversable || !nouvelleTraversable) {
            System.out.println("Déplacement bloqué :");
            System.out.println(" - Tuile actuelle (" + actuelle.getX() + "," + actuelle.getY() + ") traversable côté "
                    + directionActuelle + " ? " + actuelTraversable);
            System.out.println(" - Tuile nouvelle (" + nouvelle.getX() + "," + nouvelle.getY() + ") traversable côté "
                    + directionNouvelle + " ? " + nouvelleTraversable);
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
        int[][] positionsDepart = { { 0, 0 }, { 0, grille[0].length - 1 }, { grille.length - 1, 0 },
                { grille.length - 1, grille[0].length - 1 } };

        for (int[] position : positionsDepart) {
            if (estLigne && position[0] == index) {
                return true; // Ligne bloquée
            } else if (!estLigne && position[1] == index) {
                return true; // Colonne bloquée
            }
        }
        return false;
    }

}
