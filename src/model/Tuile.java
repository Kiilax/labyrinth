package model;

public abstract class Tuile {
    protected Direction[] traversables;
    protected int orientation;
    private Tresor tresor;

    public Tuile(int orientation) {
        this.orientation = orientation;
        initialiserTraversables();
    }

    /**
     * Initialise les directions traversables de la tuile
     */
    protected abstract void initialiserTraversables();

    /**
     * Récupère le trésor sur cette tuile
     * 
     * @return Le trésor sur cette tuile
     */
    public Tresor getTresor() {
        return tresor;
    }

    /**
     * Définit le trésor sur cette tuile
     * 
     * @param tresor Le trésor à définir
     */
    public void setTresor(Tresor tresor) {
        this.tresor = tresor;
    }

    /**
     * Vérifie si la tuile est traversable dans une direction donnée
     * 
     * @param direction Direction à vérifier
     * @return true si la tuile est traversable dans la direction donnée, false
     *         sinon
     */
    public boolean isTraversable(Direction direction) {
        for (Direction d : traversables) {
            if (d == direction) {
                return true;
            }
        }
        return false;
    }

    /**
     * Récupère le type de la tuile
     * 
     * @return Le type de la tuile
     */
    public abstract String getType();

    /**
     * Récupère l'orientation de la tuile
     * 
     * @return L'orientation de la tuile
     */
    public int getOrientation() {
        return orientation;
    }

    /**
     * Tourne la tuile de 90 degrés dans le sens horaire
     * et redéfinit les directions traversables
     */
    public void tourner() {
        orientation = (orientation + 1) % 4;
        initialiserTraversables();
    }
}
