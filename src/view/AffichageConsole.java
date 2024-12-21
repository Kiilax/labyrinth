package view;

import model.*;

public class AffichageConsole implements PlateauObserver {

    @Override
    public void updateAllPlateau(Tuile tuile[][], Tuile tuileSupplementaire) {
        System.out.println("\n TRESORS DU PLATEAU\n");
        for (Tuile[] row : tuile) {
            for (Tuile t : row) {
                if (t != null) {
                    System.out.print(t.getTresor() + " ");
                } else {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }

        System.out.println("\nORIENTATION DES TUILES\n");
        for (Tuile[] row : tuile) {
            for (Tuile t : row) {
                if (t != null) {
                    System.out.print(t.getOrientation() + " ");
                } else {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }

        System.out.println("\nTYPE DES TUILES\n");
        for (Tuile[] row : tuile) {
            for (Tuile t : row) {
                if (t != null) {
                    System.out.print(t.getType() + " ");
                } else {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }

        System.out.println("\nPOSITION DES TUILES\n");
        for (int i = 0; i < tuile.length; i++) {
            for (int j = 0; j < tuile[i].length; j++) {
                if (tuile[i][j] != null) {
                    System.out.print(" " + i + " " + j + " ");
                } else {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
    }

    public void updateLigne(Tuile[][] plateau, Tuile tuileSupplementaire, int index) {

    }

    public void updateColonne(Tuile[][] plateau, Tuile tuileSupplementaire, int index) {

    }

    public void updatePlayerPosition(Position oldPosition, Position position, String nom) {
        System.out.println(nom + " est en position " + position);
    }

    public void updateTuileSupp(Tuile tuileSupplementaire) {
        System.out.println("Tuile supplementaire : " + tuileSupplementaire);
    }
}
