package view;

import modele.PlateauObserver;
import modele.Tuile;

public class AffichageConsole implements PlateauObserver {

    public void updatePlateau(Tuile tuile[][], Tuile tuileSupplementaire) {
        System.out.println("\n TRESORS DU PLATEAU\n");
        for (int i = 0; i < tuile.length; i++) {
            for (int j = 0; j < tuile[i].length; j++) {
                if (tuile[i][j] != null) {
                    System.out.print(tuile[i][j].getTresor() + " ");
                } else {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }

        System.out.println("\nORIENTATION DES TUILES\n");
        for (int i = 0; i < tuile.length; i++) {
            for (int j = 0; j < tuile[i].length; j++) {
                if (tuile[i][j] != null) {
                    System.out.print(tuile[i][j].getOrientation() + " ");
                } else {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }

        System.out.println("\nTYPE DES TUILES\n");
        for (int i = 0; i < tuile.length; i++) {
            for (int j = 0; j < tuile[i].length; j++) {
                if (tuile[i][j] != null) {
                    System.out.print(tuile[i][j].getType() + " ");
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

}
