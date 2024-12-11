package model;

public class Position {
    private int x;
    private int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    /**
     * Met à jour la position du joueur selon la direction donnée
     * Si le déplacement est impossible, la position reste inchangée
     * 
     * @param direction direction du déplacement
     */
    public void updatePosition(Direction direction) {
        switch (direction) {
            case HAUT -> {
                if (this.y > 0)
                    this.y--;
            }
            case BAS -> {
                if (this.y < 6)
                    this.y++;
            }
            case GAUCHE -> {
                if (this.x > 0)
                    this.x--;
            }
            case DROITE -> {
                if (this.x < 6)
                    this.x++;
            }
            default -> {
                // No action needed
            }
        }
    }

    public boolean equals(Position autrePos) {
        return this.x == autrePos.getX() && this.y == autrePos.getY();
    }
}