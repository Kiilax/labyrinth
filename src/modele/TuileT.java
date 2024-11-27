package modele;

import java.util.Random;

public class TuileT extends Tuile {
    private Direction[] directions;

    public TuileT(Tresor tresor) {
        super(tresor);
        setDirections();
    }

    /**
     * Définit les directions possibles pour cette tuile avec une orientation
     * aléatoire.
     */
    private void setDirections() {
        Random random = new Random();
        int rd = random.nextInt(4);

        switch (rd) {
            case 0:
                directions = new Direction[] { Direction.HAUT, Direction.DROITE, Direction.BAS };
                break;
            case 1:
                directions = new Direction[] { Direction.DROITE, Direction.BAS, Direction.GAUCHE };
                break;
            case 2:
                directions = new Direction[] { Direction.BAS, Direction.GAUCHE, Direction.HAUT };
                break;
            case 3:
                directions = new Direction[] { Direction.GAUCHE, Direction.HAUT, Direction.DROITE };
                break;
        }
    }

    public Direction[] getDirections() {
        return directions;
    }
}
