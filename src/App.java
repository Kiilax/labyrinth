import java.util.ArrayList;
import java.util.Arrays;

import modele.*;
import view.Affichage;

public class App {
    public static void main(String[] args) throws Exception {
        Affichage vue = new Affichage();
        ArrayList<Tresor> tresors = new ArrayList<>(Arrays.asList(Tresor.values()));
        Plateau plateau = new Plateau(tresors, vue);
    }
}
