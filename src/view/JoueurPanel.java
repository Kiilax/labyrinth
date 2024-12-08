package view;

import javax.swing.*;
import java.awt.*;

public class JoueurPanel extends JPanel {
    public JoueurPanel() {
        setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        JLabel nomJoueur = new JLabel("Joueur 1");
        JButton button = new JButton("^");
        JButton button2 = new JButton(">");
        JButton button3 = new JButton("<");
        JButton button4 = new JButton("v");

        add(nomJoueur, BorderLayout.CENTER);
        add(button, BorderLayout.NORTH);
        add(button2, BorderLayout.EAST);
        add(button3, BorderLayout.WEST);
        add(button4, BorderLayout.SOUTH);
    }

}
