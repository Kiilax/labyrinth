package modele;

// Classe pour les tuiles de type angle
class TuileAngle extends Tuile {
    private int orientation; // Orientation (0-3)

    public TuileAngle(int orientation) {
        super("angle");
        this.orientation = orientation;
    }

    @Override
    protected void initialiserTraversables() {
        switch (orientation) {
            case 0 -> {
                traversables[0] = Direction.Haut;
                traversables[1] = Direction.Droite;
            }
            case 1 -> {
                traversables[1] = Direction.Droite;
                traversables[2] = Direction.Bas;
            }
            case 2 -> {
                traversables[2] = Direction.Bas;
                traversables[3] = Direction.Gauche;
            }
            case 3 -> {
                traversables[3] = Direction.Gauche;
                traversables[0] = Direction.Haut;
            }
        }
    }
}