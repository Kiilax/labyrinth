package modele;

public abstract class Tuile {
    protected Direction[] traversables; // Directions traversables (null si non traversable)
    protected int orientation;
    private Tresor tresor; // Le trésor sur cette tuile (null si aucun)

    public Tuile(int orientation) {
        this.orientation = orientation;
        initialiserTraversables();
    }

    // attribue la traversabilité
    protected abstract void initialiserTraversables();

    // Donne le trésor de la tuile
    public Tresor getTresor() {
        return tresor;
    }

    public void setTresor(Tresor tresor) {
        this.tresor = tresor;
    }

    // Vérifie si un côté est traversable
    public boolean isTraversable(Direction direction) {
        for (Direction d : traversables) {
            if (d == direction) {
                return true;
            }
        }
        return false;
    }

    public abstract String getType();

    public int getOrientation() {
        return orientation;
    }

    public void tourner() {
        orientation = (orientation + 1) % 4;
        initialiserTraversables();
    }

    @Override
    public String toString() {
        // Représentation des directions traversables
        StringBuilder traversabilites = new StringBuilder("[");
        for (Direction d : traversables) {
            traversabilites.append(d != null ? d.name().charAt(0) : "0");
        }
        traversabilites.append("]");

        // Affichage du trésor
        String affichageTresor = (tresor != null) ? "T:" + tresor : "   ";

        return getType() + traversabilites + " " + affichageTresor;
    }
}
