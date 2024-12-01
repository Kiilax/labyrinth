import modele.*;
import view.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Jeu jeu = new Jeu();
        // Affichage vue = new Affichage();
        AffichageConsole vueConsole = new AffichageConsole();

        // jeu.addPlateauObserver(vue);
        jeu.addPlateauObserver(vueConsole);
        // for (int i = 0; i < 7; i++) {
        // jeu.deplacerLigne(1);
        // }

        // jeu.switchJoueurActif();
        jeu.deplacerJoueurActif(Direction.HAUT);

    }
}
