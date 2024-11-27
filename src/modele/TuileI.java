package modele;

import java.util.Random;

public class TuileI extends Tuile {
    private Direction[] directions;

    public TuileI(Tresor tresor) {
        super(tresor);
        setDirections();
    }

    /**
     * Définit les directions possibles pour cette tuile avec une orientation
     * aléatoire.
     */
    private void setDirections() {
        Random random = new Random();
        int rd = random.nextInt(2);

        if (rd == 0) {
            directions = new Direction[] { Direction.HAUT, Direction.BAS };
        } else {
            directions = new Direction[] { Direction.GAUCHE, Direction.DROITE };
        }
    }

    public Direction[] getDirections() {
        return directions;
    }
}
