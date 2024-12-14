package model;

public class Position {
    private int ligne;
    private int colonne;

    public Position(int ligne, int colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
    }

    public int getLigne() {
        return ligne;
    }

    public int getColonne() {
        return colonne;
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
                if (this.ligne > 0)
                    this.ligne--;
                break;
            }
            case BAS -> {
                if (this.ligne < 6)
                    this.ligne++;
                break;
            }
            case GAUCHE -> {
                if (this.colonne > 0)
                    this.colonne--;
                break;
            }
            case DROITE -> {
                if (this.colonne < 6)
                    this.colonne++;
                break;
            }
            default -> {
                // No action needed
            }
        }
    }

    public boolean equals(Position autrePos) {
        return this.ligne == autrePos.getLigne() && this.colonne == autrePos.getColonne();
    }
}