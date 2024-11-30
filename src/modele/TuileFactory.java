package modele;

public class TuileFactory {
    public TuileFactory() {
    }

    public Tuile buildTuileAngle(Tresor tresor, int orientation) {
        return new TuileT(tresor, orientation);
    }

    public Tuile buildTuileDroite(Tresor tresor, int orientation) {
        return new TuileDroite(tresor, orientation);
    }

    public Tuile buildTuileT(Tresor tresor, int orientation) {
        return new TuileT(tresor, orientation);
    }
}