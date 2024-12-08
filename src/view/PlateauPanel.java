package view;

import modele.*;
import Controleur.*;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Random;

import javax.imageio.ImageIO;

public class PlateauPanel extends JPanel implements PlateauObserver {
    private String tuileL;
    private String tuileI;
    private String tuileT;
    private Controler controler;

    public PlateauPanel(Controler controler) {
        this.controler = controler;
        setBackground(Color.GRAY);
        setSize(900, 900);
        setLocation(0, 0);
        setLayout(new GridLayout(9, 9));

        tuileL = "src/view/img/tuile_angle.png";
        tuileI = "src/view/img/tuile_line.png";
        tuileT = "src/view/img/tuile_T.png";
    }

    public void updatePlateau(Tuile[][] plateau, Tuile tuileSupplementaire) {
        removeAll();
        for (int i = 0; i < 10; i++) {
            if (i == 2) {
                JButton button = new JButton("v");
                button.setBorder(BorderFactory.createEmptyBorder());
                button.addActionListener(e -> {
                    controler.moveDown(1);
                });
                add(button);
            } else if (i == 4) {
                JButton button = new JButton("v");
                button.setBorder(BorderFactory.createEmptyBorder());
                button.addActionListener(e -> {
                    controler.moveDown(3);
                });
                add(button);
            } else if (i == 6) {
                JButton button = new JButton("v");
                button.setBorder(BorderFactory.createEmptyBorder());
                button.addActionListener(e -> {
                    controler.moveDown(5);
                });
                add(button);
            } else {
                JLabel label = new JLabel();
                label.setBorder(BorderFactory.createEmptyBorder());
                add(label);
            }
        }
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (plateau[i][j].getType().equals("L")) {
                    createTuile(plateau[i][j].getOrientation(), tuileL);
                } else if (plateau[i][j].getType().equals("I")) {
                    createTuile(plateau[i][j].getOrientation(), tuileI);
                } else {
                    createTuile(plateau[i][j].getOrientation(), tuileT);
                }
            }
            if (i == 1) {
                JButton button = new JButton("<");
                button.setBorder(BorderFactory.createEmptyBorder());
                button.addActionListener(e -> {
                    controler.moveLeft(1);
                });
                add(button);
                JLabel label = new JLabel();
                label.setBorder(BorderFactory.createEmptyBorder());
                add(label);
            } else if (i == 3) {
                JButton button = new JButton("<");
                button.setBorder(BorderFactory.createEmptyBorder());
                button.addActionListener(e -> {
                    controler.moveLeft(3);
                });
                add(button);
                JLabel label = new JLabel();
                label.setBorder(BorderFactory.createEmptyBorder());
                add(label);
            } else if (i == 5) {
                JButton button = new JButton("<");
                button.setBorder(BorderFactory.createEmptyBorder());
                button.addActionListener(e -> {
                    controler.moveLeft(5);
                });
                add(button);
                JLabel label = new JLabel();
                label.setBorder(BorderFactory.createEmptyBorder());
                add(label);
            } else if (i == 0) {
                JLabel label = new JLabel();
                label.setBorder(BorderFactory.createEmptyBorder());
                add(label);
                JButton button = new JButton(">");
                button.setBorder(BorderFactory.createEmptyBorder());
                button.addActionListener(e -> {
                    controler.moveRight(1);
                });
                add(button);
            } else if (i == 2) {
                JLabel label = new JLabel();
                label.setBorder(BorderFactory.createEmptyBorder());
                add(label);
                JButton button = new JButton(">");
                button.setBorder(BorderFactory.createEmptyBorder());
                button.addActionListener(e -> {
                    controler.moveRight(3);
                });
                add(button);
            } else if (i == 4) {
                JLabel label = new JLabel();
                label.setBorder(BorderFactory.createEmptyBorder());
                add(label);
                JButton button = new JButton(">");
                button.setBorder(BorderFactory.createEmptyBorder());
                button.addActionListener(e -> {
                    controler.moveRight(5);
                });
                add(button);
            }
        }
        for (int i = 0; i < 9; i++) {
            if (i == 3 || i == 5 || i == 7) {
                JButton button = new JButton("^");
                button.setBorder(BorderFactory.createEmptyBorder());
                add(button);
            } else {
                JLabel label = new JLabel();
                label.setBorder(BorderFactory.createEmptyBorder());
                add(label);
            }
        }

        if (tuileSupplementaire.getType().equals("L")) {
            createTuile(tuileSupplementaire.getOrientation(), tuileL);
        } else if (tuileSupplementaire.getType().equals("I")) {
            createTuile(tuileSupplementaire.getOrientation(), tuileI);
        } else {
            createTuile(tuileSupplementaire.getOrientation(), tuileT);
        }

        revalidate();
        repaint();
    }

    private void createTuile(int orientation, String imgPath) {
        JLabel label = new JLabel();
        BufferedImage img = null;
        try {
            img = ImageIO.read(new File(imgPath));
        } catch (IOException e) {
            e.printStackTrace();
        }
        Random rand = new Random();
        int random = rand.nextInt(2, 31);
        if (random > 10) {

            try {
                img = merge(imgPath, "src/view/img/tresors/tresor_" + random + ".png");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        switch (orientation) {
            case 1:
                img = rotateClockwise(img);
                break;
            case 2:
                img = rotateClockwise(img);
                img = rotateClockwise(img);
                break;
            case 3:
                img = rotateClockwise(img);
                img = rotateClockwise(img);
                img = rotateClockwise(img);
                break;
            default:
                break;
        }
        label.setIcon(new ImageIcon(img.getScaledInstance(100, 100, Image.SCALE_SMOOTH)));
        label.setBorder(BorderFactory.createEmptyBorder());
        add(label);
    }

    private static BufferedImage rotateClockwise(final BufferedImage original) throws IllegalArgumentException {
        return rotate(original, 0.5 * Math.PI);
    }

    private static BufferedImage rotate(final BufferedImage original, double angle) throws IllegalArgumentException {
        if (original.getWidth() != original.getHeight())
            throw new IllegalArgumentException("Original image must have same width and height.");
        BufferedImage rotated = new BufferedImage(original.getWidth(), original.getHeight(), original.getType());
        Graphics2D graphic = rotated.createGraphics();
        graphic.rotate(angle, original.getWidth() / 2., original.getHeight() / 2.);
        graphic.drawRenderedImage(original, null);
        graphic.dispose();
        return rotated;
    }

    private static BufferedImage merge(String backgroundPath, String... foregroundPaths) throws IOException {
        BufferedImage image1 = ImageIO.read(new File(backgroundPath));
        BufferedImage mergedImage = new BufferedImage(image1.getWidth(), image1.getHeight(),
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = mergedImage.createGraphics();
        g2d.drawImage(image1, 0, 0, null);
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER));
        for (String path : foregroundPaths) {
            BufferedImage image2 = ImageIO.read(new File(path));
            g2d.drawImage(image2, 0, 0, null);
        }
        g2d.dispose();
        return mergedImage;
    }

}
