package modele;

// Classe pour les tuiles de type angle
class TuileAngle extends Tuile {
    private int orientation; // Orientation (0-3)

    public TuileAngle(int orientation) {
        super("angle");
        this.orientation = orientation;
    }

    protected void initialiserTraversables() {
        switch (orientation) {
            case 0:
                traversables = new Direction[] { Direction.HAUT, Direction.DROITE };
                break;
            case 1:
                traversables = new Direction[] { Direction.DROITE, Direction.BAS };
                break;
            case 2:
                traversables = new Direction[] { Direction.BAS, Direction.GAUCHE };
                break;
            case 3:
                traversables = new Direction[] { Direction.GAUCHE, Direction.HAUT };
                break;
        }
    }
}