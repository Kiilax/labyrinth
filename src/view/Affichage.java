package view;

import java.awt.*;
import javax.swing.*;

public class Affichage extends JFrame {

    public Affichage(PlateauPanel gridPanel) {
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1650, 1080);

        add(gridPanel);
        add(new JoueurPanel());

        setVisible(true);
    }
}