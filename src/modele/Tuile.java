package modele;


    
public abstract class Tuile {
    private String type; // Type de tuile : "T", "angle", "droite"
    protected Direction[] traversables; // Directions traversables (null si non traversable)
    private Tresor tresor; // Le trésor sur cette tuile (null si aucun)

    public Tuile(String type) {
        this.type = type;
        this.traversables = new Direction[4]; // Haut, Droite, Bas, Gauche
        this.tresor = null;
        initialiserTraversables();
    }
    // attribue la traversabilité
    protected abstract void initialiserTraversables(); 

    // Indique si un trésor est présent
    public boolean hasTresor() {
        return this.tresor != null;
    }

    // Place un trésor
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

    public String getType() {
        return type;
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

        return type + traversabilites + " " + affichageTresor;
    }
}


