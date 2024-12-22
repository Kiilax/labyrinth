package model;

class TuileDroite extends Tuile {
    public TuileDroite(int orientation) {
        super(orientation);
    }

    @Override
    protected void initialiserTraversables() {
        if (orientation % 2 == 0) {
            traversables = new Direction[] { Direction.HAUT, Direction.BAS };
        } else {
            traversables = new Direction[] { Direction.GAUCHE, Direction.DROITE };
        }
    }

    @Override
    public String getType() {
        return "I";
    }
}