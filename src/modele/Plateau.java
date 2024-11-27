package modele;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class Plateau extends Observable {
    private Tuile[][] grille;
    private Tuile tuileSupplementaire;
    private List<Tresor> listeTresors;
    

    public Plateau(List<Tresor> tresor ) {
        this.grille = new Tuile[7][7];
        this.listeTresors = tresor;
        genererPlateauInitial();
    }

    private void genererPlateauInitial() {
        // Créer une liste de positions disponibles sur le plateau
        List<int[]> positionsDisponibles = new ArrayList<>();

        // Remplir les positions disponibles avec toutes les coordonnées du plateau
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                positionsDisponibles.add(new int[]{i, j});
            }
        }

        // Mélanger aléatoirement les positions disponibles
        Collections.shuffle(positionsDisponibles);

        // Iterator sur les trésors
        Iterator<Tresor> tresorIterator = listeTresors.iterator();

        // Génération du plateau
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                String type;

                // Déterminer le type de tuile en fonction de la position
                if ((i == 0 && j == 0) || (i == 0 && j == 6) || (i == 6 && j == 0) || (i == 6 && j == 6)) {
                    type = "T"; // Croisements fixes pour coins
                } else if (i % 2 == 0 && j % 2 == 0) {
                    type = "T"; // Croisements internes
                } else if (i % 2 == 0 || j % 2 == 0) {
                    type = "droite"; // Lignes droites
                } else {
                    type = "angle"; // Angles pour autres cas
                }

                // Création de la tuile
                Tuile tuile;
                if (type.equals("T")) {
                    tuile = new TuileT(new Random().nextInt(4)); // Orientation aléatoire
                } else if (type.equals("angle")) {
                    tuile = new TuileAngle(new Random().nextInt(4)); // Orientation aléatoire
                } else {
                    tuile = new TuileDroite(new Random().nextInt(2)); // Orientation aléatoire
                }

                // Si des trésors sont encore dans la liste, placer le prochain trésor sur la prochaine position disponible
                if (tresorIterator.hasNext()) {
                    // Prendre une position aléatoire disponible
                    int[] position = positionsDisponibles.remove(0); // Supprimer la position utilisée

                    // Placer le trésor sur la tuile correspondante
                    tuile.setTresor(tresorIterator.next());
                }

                // Ajouter la tuile au plateau
                grille[i][j] = tuile;
            }
        }
        this.tuileSupplementaire = new TuileT(new Random().nextInt(4)); 
    }
    
    
    
    public Tuile[][] getGrille() {
        return grille;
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
        notifyObservers();
    }


    public boolean deplacementValide(int xActuel, int yActuel, int xNouvel, int yNouvel) {
        // Vérification des limites du plateau
        if (xNouvel < 0 || xNouvel >= grille.length || yNouvel < 0 || yNouvel >= grille[0].length) {
            System.out.println("Déplacement invalide : hors limites.");
            return false;
        }
    
        // Vérification si la case cible est adjacente à la case actuelle
        if (Math.abs(xActuel - xNouvel) + Math.abs(yActuel - yNouvel) != 1) {
            System.out.println("Déplacement invalide : case non adjacente.");
            return false;
        }
    
        // Récupération des tuiles actuelle et cible
        Tuile tuileActuelle = grille[xActuel][yActuel];
        Tuile tuileNouvelle = grille[xNouvel][yNouvel];
    
        // Détermination des côtés à vérifier (haut, droite, bas, gauche)
        int coteActuel, coteNouvel;
        if (xNouvel == xActuel - 1 && yNouvel == yActuel) { // Haut
            coteActuel = 0;
            coteNouvel = 2;
        } else if (xNouvel == xActuel + 1 && yNouvel == yActuel) { // Bas
            coteActuel = 2;
            coteNouvel = 0;
        } else if (yNouvel == yActuel - 1) { // Gauche
            coteActuel = 3;
            coteNouvel = 1;
        } else { // Droite
            coteActuel = 1;
            coteNouvel = 3;
        }
    
        // Vérification de la traversabilité sur les deux côtés
        boolean actuelTraversable = tuileActuelle.isTraversable(coteActuel);
        boolean nouvelleTraversable = tuileNouvelle.isTraversable(coteNouvel);
    
        if (!actuelTraversable || !nouvelleTraversable) {
            System.out.println("Déplacement bloqué :");
            System.out.println(" - Tuile actuelle (" + xActuel + "," + yActuel + ") traversable côté " + coteActuel + " ? " + actuelTraversable);
            System.out.println(" - Tuile nouvelle (" + xNouvel + "," + yNouvel + ") traversable côté " + coteNouvel + " ? " + nouvelleTraversable);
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
        int[][] positionsDepart = {{0, 0}, {0, grille[0].length - 1}, {grille.length - 1, 0}, {grille.length - 1, grille[0].length - 1}};
    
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
