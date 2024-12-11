package model;

// Classe pour les tuiles droites
class TuileDroite extends Tuile {
    public TuileDroite(int orientation) {
        super(orientation);
    }

    @Override
    protected void initialiserTraversables() {
        if (orientation % 2 == 0) { // Ligne verticale
            traversables = new Direction[] { Direction.HAUT, Direction.BAS };
        } else { // Ligne horizontale
            traversables = new Direction[] { Direction.GAUCHE, Direction.DROITE };
        }
    }

    @Override
    public String getType() {
        return "I";
    }
}