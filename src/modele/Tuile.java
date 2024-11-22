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
        boolean[] baseTraversables = switch (type) {
            case "T" -> new boolean[]{true, true, true, false}; // Haut, Droite, Bas, Gauche
            case "angle" -> new boolean[]{true, true, false, false};
            case "droite" -> new boolean[]{true, false, true, false};
            default -> new boolean[]{false, false, false, false};
        };
    
        // Appliquer l'orientation
        for (int i = 0; i < 4; i++) {
            traversables[(i + orientation) % 4] = baseTraversables[i];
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
            case "angle" -> "L"+ " (" + orientation + ")";
            case "ligne" -> "I"+ " (" + orientation + ")";
            case "croisement" -> "T"+ " (" + orientation + ")";
            default -> "?";// Par défaut, si un type inconnu est trouvé
        }; 
    }
    
    
}


