package modele;

public abstract class Tuile {
    protected Tresor tresor; // Le trésor sur cette tuile (null si aucun)

    public Tuile(Tresor tresor) {
        if (tresor != null) {
            this.tresor = tresor;
        }
    }

    /**
     * Récupérer le trésor sur la tuile. Si il n'y a pas de trésor, retourne null.
     * 
     * @return Le trésor sur la tuile, ou null si il n'y en a pas.
     */
    public Tresor getTresor() {
        return tresor;
    }

    /**
     * Donne toutes les directions possibles pour cette tuile.
     * 
     * @return Un tableau de directions possibles.
     */
    public abstract Direction[] getDirections();

    // nous indique si le coté est tra
    // public boolean isTraversable(int cote) {
    // return traversables[cote];
    // }

    @Override
    public String toString() {
        // Construire une chaîne représentant les côtés traversables
        StringBuilder traversabilites = new StringBuilder();
        for (boolean traversable : traversables) {
            traversabilites.append(traversable ? "1" : "0");
        }

        // Vérifier si un trésor est présent sur la tuile
        String affichageTresor = (tresor != null) ? "T:" + tresor : "   ";

        return switch (type) {
            case "angle" -> "L[" + traversabilites + "] " + affichageTresor;
            case "droite" -> "I[" + traversabilites + "] " + affichageTresor;
            case "T" -> "T[" + traversabilites + "] " + affichageTresor;
            default -> "?[" + traversabilites + "] " + affichageTresor;
        };
    }

}
