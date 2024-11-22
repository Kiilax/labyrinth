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
                grille[i][j] = new Tuile("T", 0); // Exemple d'une configuration initiale
            }
        }
        tuileSupplementaire = new Tuile("angle", 0);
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
        // Vérifier les limites du plateau
        if (xNouvel < 0 || xNouvel >= grille.length || yNouvel < 0 || yNouvel >= grille[0].length) {
            return false;
        }

        // temporairement on dit que tout est traversable 
        return true;
    }
}
