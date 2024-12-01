package modele;

import java.util.*;

public class Plateau {
    private Tuile[][] grille;
    private Tuile tuileSupplementaire;
    private ArrayList<PlateauObserver> observers = new ArrayList<>();

    public Plateau(ArrayList<Tresor> tresor) {
        this.grille = new Tuile[7][7];
        genererPlateauInitial(tresor);
    }

    public void addObserver(PlateauObserver observer) {
        observers.add(observer);
        notifyPlateau();
    }

    private void notifyPlateau() {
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

    /**
     * Déplacer la tuile supplémentaire sur une ligne ou une colonne
     * 
     * @param index    Indice de la ligne ou de la colonne
     * @param estLigne Vrai si la tuile doit être déplacée sur une ligne, faux pour
     *                 une colonne
     */
    public void deplacerTuileSupplementaire(int index, Direction dircetion) {
        if (dircetion == Direction.GAUCHE || dircetion == Direction.DROITE) {
            if (index % 2 == 0) {
                throw new IllegalArgumentException("Impossible de déplacer cette ligne !");
            }
            deplacerLigne(index);
        } else {
            if (index % 2 == 0) {
                throw new IllegalArgumentException("Impossible de déplacer cette colonne !");
            }
            deplacerColonne(index);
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

        Position nouvelle = new Position(actuelle.getX(), actuelle.getY());
        nouvelle.updatePosition(direction);

        if (nouvelle.equals(actuelle)) {
            System.out.println("Déplacement bloqué, limite du plateau atteinte.");
            return false;
        }

        // Récupération des tuiles actuelle et cible
        Tuile tuileActuelle = grille[actuelle.getX()][actuelle.getY()];
        Tuile tuileNouvelle = grille[nouvelle.getX()][nouvelle.getY()];

        Direction traversableTuileSuivante;
        switch (direction) {
            case HAUT:
                traversableTuileSuivante = Direction.BAS;
                break;
            case BAS:
                traversableTuileSuivante = Direction.HAUT;
                break;
            case GAUCHE:
                traversableTuileSuivante = Direction.DROITE;
                break;
            case DROITE:
                traversableTuileSuivante = Direction.GAUCHE;
                break;
            default:
                traversableTuileSuivante = null;
        }

        if (!tuileActuelle.isTraversable(direction)) {
            System.out.println("Déplacement bloqué :");
            System.out.println(" - Tuile actuelle non traversable côté " + direction);
            return false;
        }
        if (!tuileNouvelle.isTraversable(traversableTuileSuivante)) {
            System.out.println("Déplacement bloqué :");
            System.out.println(" - Tuile suivante non traversable côté " + traversableTuileSuivante);
            return false;
        }
        return true;
    }

    private void deplacerLigne(int ligne) {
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
        notifyPlateau();
    }

    private void deplacerColonne(int colonne) {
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
        notifyPlateau();
    }

    public Tresor getTresor(Position position) {
        return grille[position.getY()][position.getX()].getTresor();
    }
}
