package view;

import controler.Controler;
import javax.swing.*;
import java.awt.*;

public class JoueurPanel extends JPanel {
    public JoueurPanel(Controler controler) {
        setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        JLabel nomJoueur = new JLabel("Joueur 1");
        JButton btnUp = new JButton("^");
        btnUp.addActionListener(e -> {
            controler.movePlayerUp();
        });
        JButton btnRight = new JButton(">");
        btnRight.addActionListener(e -> {
            controler.movePlayerRight();
        });
        JButton btnLeft = new JButton("<");
        btnLeft.addActionListener(e -> {
            controler.movePlayerLeft();
        });
        JButton btnDown = new JButton("v");
        btnDown.addActionListener(e -> {
            controler.movePlayerDown();
        });

        add(nomJoueur, BorderLayout.CENTER);
        add(btnUp, BorderLayout.NORTH);
        add(btnRight, BorderLayout.EAST);
        add(btnLeft, BorderLayout.WEST);
        add(btnDown, BorderLayout.SOUTH);
    }

}
