package modele;

// Classe pour les tuiles de type angle
class TuileAngle extends Tuile {
    public TuileAngle(Tresor tresor, int orientation) {
        super(tresor, orientation);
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

    public String getType() {
        return "L";
    }
}