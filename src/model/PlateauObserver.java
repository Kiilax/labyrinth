package model;

public interface PlateauObserver {
    void updateAllPlateau(Tuile[][] plateau, Tuile tuileSupplementaire);

    void updateLigne(Tuile[][] plateau, Tuile tuileSupplementaire, int index);

    void updateColonne(Tuile[][] plateau, Tuile tuileSupplementaire, int index);

    void updatePlayerPosition(Position oldPosition, Position newPosition, String nom);

    void updateTuileSupp(Tuile tuileSupplementaire);
}
