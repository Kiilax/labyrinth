package view;

import java.awt.*;
import javax.swing.*;

import model.*;
import controler.*;

public class Affichage extends JFrame implements JeuObserver {
    private final Controler controler;

    public Affichage(PlateauPanel gridPanel, JoueurPanel joueurPanel, Controler controler) {
        this.controler = controler;
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 800);

        add(gridPanel);
        add(joueurPanel);

        setVisible(true);
    }

    /**
     * Met à jour l'affichage de la fin de partie avec le gagnant et un bouton pour
     * rejouer
     */
    public void updateFinDePartie(Joueur gagnant) {
        getContentPane().removeAll();

        JPanel panel = new JPanel();

        JLabel label = new JLabel("Le joueur " + gagnant.getNom() + " a gagné !");
        JButton btn = new JButton("Rejouer");
        btn.addActionListener(e -> restart());

        panel.add(label);
        panel.add(btn);

        add(panel);

        revalidate();
        repaint();
    }

    /**
     * Redémarre une partie
     */
    private void restart() {
        controler.restart();
        this.dispose();
    }
}