package modele;

// Classe pour les tuiles droites
class TuileDroite extends Tuile {
    private int orientation; // Orientation (0 ou 1)

    public TuileDroite(int orientation) {
        super("droite");
        this.orientation = orientation;
    }

    protected void initialiserTraversables() {
        if (orientation % 2 == 0) { // Ligne verticale
            traversables = new Direction[] { Direction.HAUT, Direction.BAS };
        } else { // Ligne horizontale
            traversables = new Direction[] { Direction.GAUCHE, Direction.DROITE };
        }
    }
}