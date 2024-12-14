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
    JLabel tresor = new JLabel();
    private BufferedImage imageTresor = null;

    public JoueurPanel(Controler controler) {
        setBackground(Color.WHITE);
        setLayout(new BorderLayout());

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

        tresor = new JLabel();
        tresor.setPreferredSize(new Dimension(100, 100));
        add(btnUp, BorderLayout.NORTH);
        add(btnRight, BorderLayout.EAST);
        add(btnLeft, BorderLayout.WEST);
        add(btnDown, BorderLayout.SOUTH);

        add(tresor, BorderLayout.CENTER);
    }

    @Override
    public void updateTresor(Tresor tresor) {
        System.out.println("Tresor affiché : " + tresor);
        try {
            imageTresor = ImageIO.read(new File("src/view/img/tresors/" + tresor + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.tresor.setIcon(new ImageIcon(imageTresor.getScaledInstance(100, 100, Image.SCALE_SMOOTH)));
    }

}
