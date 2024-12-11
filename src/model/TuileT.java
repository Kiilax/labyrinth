package model;

// Classe pour les tuiles de type T
class TuileT extends Tuile {
    public TuileT(int orientation) {
        super(orientation);
    }

    @Override
    protected void initialiserTraversables() {
        switch (orientation) {
            case 0 -> traversables = new Direction[] { Direction.HAUT, Direction.DROITE, Direction.BAS };
            case 1 -> traversables = new Direction[] { Direction.DROITE, Direction.BAS, Direction.GAUCHE };
            case 2 -> traversables = new Direction[] { Direction.BAS, Direction.GAUCHE, Direction.HAUT };
            case 3 -> traversables = new Direction[] { Direction.GAUCHE, Direction.HAUT, Direction.DROITE };
        }
    }

    @Override
    public String getType() {
        return "T";
    }
}
