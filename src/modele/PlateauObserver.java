package modele;

import java.io.IOException;

public interface PlateauObserver {
    void updatePlateau(Tuile[][] plateau, Tuile tuileSupplementaire);
}
