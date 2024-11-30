package modele;

// Classe pour les tuiles de type T
class TuileT extends Tuile {
    private int orientation; // Orientation (0-3)

    public TuileT(Tresor tresor, int orientation) {
        super(tresor, orientation);
    }

    protected void initialiserTraversables() {
        switch (orientation) {
            case 0:
                traversables = new Direction[] { Direction.HAUT, Direction.DROITE, Direction.BAS };
                break;
            case 1:
                traversables = new Direction[] { Direction.DROITE, Direction.BAS, Direction.GAUCHE };
                break;
            case 2:
                traversables = new Direction[] { Direction.BAS, Direction.GAUCHE, Direction.HAUT };
                break;
            case 3:
                traversables = new Direction[] { Direction.GAUCHE, Direction.HAUT, Direction.DROITE };
                break;
        }
    }

    public String getType() {
        return "T";
    }
}
