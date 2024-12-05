package modele;

public class TuileFactory {
    public TuileFactory() {
    }

    public Tuile buildTuileAngle(int orientation) {
        return new TuileAngle(orientation);
    }

    public Tuile buildTuileDroite(int orientation) {
        return new TuileDroite(orientation);
    }

    public Tuile buildTuileT(int orientation) {
        return new TuileT(orientation);
    }
}