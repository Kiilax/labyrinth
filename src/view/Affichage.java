package view;

import modele.*;
import java.util.Random;
import javax.swing.*;
import java.awt.*;

public class Affichage extends JFrame implements PlateauObserver {
    public void updatePlateau(Tuile[][] plateau, Tuile tuileSupplementaire) {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1650, 1080);
        // setLayout(new FlowLayout());

        JPanel gridPanel = new JPanel(new GridLayout(7, 7, 0, 0));
        gridPanel.setBackground(Color.BLACK);
        gridPanel.setSize(700, 700);
        gridPanel.setLocation(0, 0);

        ImageIcon image1 = new ImageIcon("src/view/img/tuile_angle.png");
        ImageIcon image2 = new ImageIcon("src/view/img/tuile_line.png");
        ImageIcon image3 = new ImageIcon("src/view/img/tuile_T.png");

        ImageIcon scaledImage1 = new ImageIcon(
                image1.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
        ImageIcon scaledImage2 = new ImageIcon(
                image2.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
        ImageIcon scaledImage3 = new ImageIcon(
                image3.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));

        ImageIcon[] images = { scaledImage1, scaledImage2, scaledImage3 };

        // Remplissage de la grille
        Random random = new Random();
        for (int i = 0; i < 49; i++) {
            JLabel label = new JLabel();
            label.setIcon(images[random.nextInt(images.length)]);
            label.setBorder(BorderFactory.createEmptyBorder());
            gridPanel.add(label);
        }

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLocation(500, 500);
        JButton button = new JButton("Start");
        buttonPanel.add(button);

        add(gridPanel);
        add(buttonPanel);

        setVisible(true);
    }
}