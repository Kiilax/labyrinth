package model;

public class TuileFactory {
    public TuileFactory() {
    }

    /**
     * Construit une tuile de type angle
     * 
     * @param orientation Orientation de la tuile
     * @return La tuile de type angle
     */
    public Tuile buildTuileAngle(int orientation) {
        return new TuileAngle(orientation);
    }

    /**
     * Construit une tuile de type droite
     * 
     * @param orientation Orientation de la tuile
     * @return La tuile de type droite
     */
    public Tuile buildTuileDroite(int orientation) {
        return new TuileDroite(orientation);
    }

    /**
     * Construit une tuile de type T
     * 
     * @param orientation Orientation de la tuile
     * @return La tuile de type T
     */
    public Tuile buildTuileT(int orientation) {
        return new TuileT(orientation);
    }
}