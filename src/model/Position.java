package model;

public class Position {
    private int ligne;
    private int colonne;

    public Position(int ligne, int colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
    }

    /**
     * Retourne la ligne de la position
     * 
     * @return la ligne de la position
     */
    public int getLigne() {
        return ligne;
    }

    /**
     * Retourne la colonne de la position
     * 
     * @return la colonne de la position
     */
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

    /**
     * Vérifie si la position est égale à une autre position
     * 
     * @param autrePos autre position à comparer
     * @return true si les positions sont égales, false sinon
     */
    public boolean equals(Position autrePos) {
        return this.ligne == autrePos.getLigne() && this.colonne == autrePos.getColonne();
    }
}