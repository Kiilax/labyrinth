import java.util.*;
import modele.*;
import view.*;

public class App {
    public static void main(String[] args) throws Exception {
        // Affichage vue = new Affichage();
        AffichageConsole vueConsole = new AffichageConsole();
        ArrayList<Tresor> tresors = new ArrayList<>(Arrays.asList(Tresor.values()));
        Plateau plateau = new Plateau(tresors);

        // plateau.addObserver(vue);
        plateau.addObserver(vueConsole);

    }
}
