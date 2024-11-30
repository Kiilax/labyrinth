package view;

import modele.PlateauObserver;
import modele.Tuile;

public class AffichageConsole implements PlateauObserver {

    public void updatePlateau(Tuile tuile[][], Tuile tuileSupplementaire) {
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
    }

}
