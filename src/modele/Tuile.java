package modele;



public class Tuile {
    private String type; // Type de tuile : "T", "angle", "droite"
    private int orientation; // Orientation  (0-3, pour 0°, 90°, 180°, 270°)
    private boolean[] traversables; // Indique si chaque côté est traversable (haut, droite, bas, gauche)

    public Tuile(String type, int orientation) {
        this.type = type;
        this.orientation = orientation;
        this.traversables = new boolean[4];
        initialiserTraversables();
    }

    private void initialiserTraversables() {
        // Définir les traversabile
        switch (type) {
            case "T" -> {
                traversables[0] = true; // Haut
                traversables[1] = true; // Droite
                traversables[2] = true; // Bas
            }
            case "angle" -> {
                traversables[0] = true; // Haut
                traversables[1] = true; // Droite
            }
            case "droite" -> {
                traversables[0] = true; // Haut
                traversables[2] = true; // Bas
            }
        }
    }

    public boolean isTraversable(int cote) {
        return traversables[cote];
    }

    public String getType() {
        return type;
    }
    
    @Override
    public String toString() {
        return switch (type) {
            case "angle" -> "C";
            case "ligne" -> "l";
            case "croisement" -> "T";
            default -> "?";
        }; // Par défaut, si un type inconnu est trouvé
    }
}
