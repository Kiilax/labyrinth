package model;

// Classe pour les tuiles de type angle
class TuileAngle extends Tuile {
    public TuileAngle(int orientation) {
        super(orientation);
    }

    @Override
    protected void initialiserTraversables() {
        switch (orientation) {
            case 0 -> traversables = new Direction[] { Direction.HAUT, Direction.DROITE };
            case 1 -> traversables = new Direction[] { Direction.DROITE, Direction.BAS };
            case 2 -> traversables = new Direction[] { Direction.BAS, Direction.GAUCHE };
            case 3 -> traversables = new Direction[] { Direction.GAUCHE, Direction.HAUT };
        }
    }

    @Override
    public String getType() {
        return "L";
    }
}