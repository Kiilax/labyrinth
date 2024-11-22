package modele;


public class Plateau extends Observable {
    private Tuile[][] grille;
    private Tuile tuileSupplementaire;

    public Plateau() {
        this.grille = new Tuile[7][7];
        genererPlateauInitial();
    }

    private void genererPlateauInitial() {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                // Définir les types de tuiles selon la position
                if ((i + j) % 2 == 0) {
                    // Tuile "croisement" (permet des déplacements vers toutes les directions)
                    grille[i][j] = new Tuile("angle", 0);
                } else if (i % 2 == 0) {
                    // Tuile "ligne" horizontale pour les lignes paires
                    grille[i][j] = new Tuile("ligne", 0); // Orientation à 90° pour être traversable horizontalement
                } else {
                    // Tuile "angle" pour les autres positions
                    // Ici, l'angle est orienté pour créer des tournants, mais pas de blocages complets
                    grille[i][j] = new Tuile("croisement", 0); // Angle avec orientation 0
                }
            }
        }
    
        // Ajouter des tuiles supplémentaires ou spéciales si nécessaire
        tuileSupplementaire = new Tuile("angle", 0); // Exemple de tuile supplémentaire, si besoin
    
        // Notifier les observateurs si nécessaire
        notifyObservers();
    }
    
    public Tuile[][] getGrille() {
        return grille;
    }

    public Tuile getTuileSupplementaire() {
        return tuileSupplementaire;
    }

    public void deplacerTuileSupplementaire(int direction) {
        // manque logique inserer ou deplacer tuille sup

        notifyObservers(); // Notifier les observateurs
    }

    public boolean deplacementValide(int xActuel, int yActuel, int xNouvel, int yNouvel) {
        // Vérification des limites du plateau
       /* if (xNouvel < 0 || xNouvel >= grille.length || yNouvel < 0 || yNouvel >= grille[0].length) {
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
    
        return true;*/
        return true; // Déplacement valide par défaut
    }
    

}
