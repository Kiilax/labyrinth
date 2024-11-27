package modele;

// Classe pour les tuiles droites
class TuileDroite extends Tuile {
    private int orientation; // Orientation (0 ou 1)

    public TuileDroite(int orientation) {
        super("droite");
        this.orientation = orientation;
    }

    @Override
    protected void initialiserTraversables() {
        if (orientation % 2 == 0) { // Ligne verticale
            traversables[0] = Direction.Haut;
            traversables[2] = Direction.Bas;
        } else { // Ligne horizontale
            traversables[1] = Direction.Droite;
            traversables[3] = Direction.Gauche;
        }
    }
}