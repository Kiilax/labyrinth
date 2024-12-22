package view;

import controler.Controler;
import model.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class JoueurPanel extends JPanel implements JoueurObserver {
    private JLabel tresor;
    private JLabel joueurNomLabel;
    private JLabel tresorsRestantsLabel;
    private JLabel tresorsObtenusLabel;

    private String nom;
    private int tresorsRestants;
    private int tresorsObtenus;

    private BufferedImage imageJoueur = null;
    private BufferedImage imageTresor = null;

    public JoueurPanel(Controler controler) {
        setBackground(Color.WHITE);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        nom = "J1";
        tresorsRestants = 6;
        tresorsObtenus = 0;

        tresor = new JLabel();
        tresor.setPreferredSize(new Dimension(100, 100));
        tresor.setHorizontalAlignment(SwingConstants.CENTER);

        joueurNomLabel = new JLabel();
        try {
            imageJoueur = ImageIO.read(new File("src/view/img/players/" + nom + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        joueurNomLabel.setIcon(new ImageIcon(imageJoueur.getScaledInstance(100, 100, Image.SCALE_SMOOTH)));

        tresorsRestantsLabel = new JLabel("Trésors restants : " + tresorsRestants);
        tresorsObtenusLabel = new JLabel("Trésors obtenus : " + tresorsObtenus);

        JButton btnUp = new JButton("^");
        btnUp.addActionListener(e -> controler.movePlayerUp());
        JButton btnRight = new JButton(">");
        btnRight.addActionListener(e -> controler.movePlayerRight());
        JButton btnLeft = new JButton("<");
        btnLeft.addActionListener(e -> controler.movePlayerLeft());
        JButton btnDown = new JButton("v");
        btnDown.addActionListener(e -> controler.movePlayerDown());

        JButton btnFinDuTour = new JButton("Fin du tour");
        btnFinDuTour.addActionListener(e -> controler.skipTurn());

        JButton btnRotate = new JButton("Rotate");
        btnRotate.addActionListener(e -> controler.rotateTuile());

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(5, 5, 5, 5);
        add(joueurNomLabel, gbc);

        gbc.gridy = 1;
        add(tresorsRestantsLabel, gbc);

        gbc.gridy = 2;
        add(tresorsObtenusLabel, gbc);

        gbc.gridy = 3;
        gbc.gridwidth = 3;
        add(tresor, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 4;
        gbc.gridx = 1;
        add(btnUp, gbc);

        gbc.gridy = 5;
        gbc.gridx = 0;
        add(btnLeft, gbc);

        gbc.gridy = 5;
        gbc.gridx = 1;
        add(btnRotate, gbc);

        gbc.gridx = 2;
        add(btnRight, gbc);

        gbc.gridy = 6;
        gbc.gridx = 1;
        add(btnDown, gbc);

        gbc.gridy = 7;
        gbc.gridx = 0;
        gbc.gridwidth = 3;
        add(btnFinDuTour, gbc);
    }

    @Override
    /**
     * Met à jour les informations du joueur
     */
    public void updateTresor(Tresor tresor, String nom, int tresorObtenus, int tresorsRestants) {
        if (tresor != null) {
            try {
                imageTresor = ImageIO.read(new File("src/view/img/tresors/" + tresor + ".png"));
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.tresor.setIcon(new ImageIcon(imageTresor.getScaledInstance(100, 100, Image.SCALE_SMOOTH)));
        } else {
            this.tresor.setIcon(null);
        }

        try {
            imageJoueur = ImageIO.read(new File("src/view/img/players/" + nom + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        joueurNomLabel.setIcon(new ImageIcon(imageJoueur.getScaledInstance(100, 100, Image.SCALE_SMOOTH)));

        tresorsRestantsLabel.setText("Trésors restants : " + tresorsRestants);
        tresorsObtenusLabel.setText("Trésors obtenus : " + tresorObtenus);
    }

}
