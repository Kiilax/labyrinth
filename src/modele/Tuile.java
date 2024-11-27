package modele;


    
abstract class Tuile {
    private String type; // Type de tuile : "T", "angle", "droite"
    private int orientation; // Orientation  (0-3, pour 0°, 90°, 180°, 270°)
    private boolean[] traversables; // Indique si chaque côté est traversable (haut, droite, bas, gauche)
    private Tresor tresor; // Le trésor sur cette tuile (null si aucun)

    public Tuile(String type, int orientation ) {
        this.type = type;
        this.orientation = orientation;
        this.traversables = new boolean[4];
        this.tresor = null;
        
        initialiserTraversables();
    }

    private void initialiserTraversables() {
        // Définir les traversabilités selon le type et l'orientation
        switch (type) {
            case "T" -> {
            switch (orientation) {
                case 0:
                    traversables[0] = true; // Haut
                    traversables[1] = true; // Droite
                    traversables[2] = true; // Bas
                    break;
                case 1:
                    traversables[1] = true; // Droite
                    traversables[2] = true; // Bas
                    traversables[3] = true; // Gauche
                    break;
                case 2:
                    traversables[2] = true; // Bas
                    traversables[3] = true; // Gauche
                    traversables[0] = true; // Haut
                    break;
                case 3:
                    traversables[3] = true; // Gauche
                    traversables[0] = true; // Haut
                    traversables[1] = true; // Droite
                    break;
                default:
                    break;
            }
            }
            case "angle" -> {
            switch (orientation) {
                case 0:
                    traversables[0] = true; // Haut
                    traversables[1] = true; // Droite
                    break;
                case 1:
                    traversables[1] = true; // Droite
                    traversables[2] = true; // Bas
                    break;
                case 2:
                    traversables[2] = true; // Bas
                    traversables[3] = true; // Gauche
                    break;
                case 3:
                    traversables[3] = true; // Gauche
                    traversables[0] = true; // Haut
                    break;
                default:
                    break;
            }
            }
            case "droite" -> {
                if (orientation % 2 == 0) { // Ligne verticale
                    traversables[0] = true;
                    traversables[2] = true;
                } else { // Ligne horizontale
                    traversables[1] = true;
                    traversables[3] = true;
                }
            }
            case "default" -> {
                // Toutes les cases traversables
                for (int i = 0; i < 4; i++) {
                    traversables[i] = true;
                }
            }
        }
    }
    
    //Nous informe de la présence d'un trésor 
    public boolean  getTresor() {
        if (this.tresor == null){
            return false ;
        }
        else {
            return true;
        }
    }

    // place un trésor 
    public void setTresor(Tresor tresor) {
        this.tresor = tresor;
    }

    // nous indique si le coté est tra
    public boolean isTraversable(int cote) {
        return traversables[cote];
    }

    public String getType() {
        return type;
    }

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


