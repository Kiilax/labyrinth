package view;

import controler.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.*;
import model.*;

public class PlateauPanel extends JPanel implements PlateauObserver {
    private final String tuileL = "src/view/img/tuile_angle.png";
    private final String tuileI = "src/view/img/tuile_line.png";
    private final String tuileT = "src/view/img/tuile_T.png";
    private final Controler controler;
    private JLabel[][] tuiles = new JLabel[7][7];
    private JLabel tuileSupplementaire = new JLabel();

    public PlateauPanel(Controler controler) {
        super();
        this.controler = controler;
        setBackground(Color.GRAY);
        setSize(900, 900);
        setLocation(0, 0);
        setLayout(new GridLayout(9, 9));
        setVisible(false);

        for (int i = 0; i < 10; i++) {
            switch (i) {
                case 2 -> {
                    createBtnMoveDown(1, "v");
                }
                case 4 -> {
                    createBtnMoveDown(3, "v");
                }
                case 6 -> {
                    createBtnMoveDown(5, "v");
                }
                default -> {
                    createLbl();
                }
            }
        }
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                JLabel label = new JLabel();
                label.setPreferredSize(new Dimension(100, 100));
                label.setBorder(BorderFactory.createEmptyBorder());
                tuiles[i][j] = label;
                add(label);
            }
            switch (i) {
                case 1 -> {
                    createBtnMoveLeft(1, "<");
                    createLbl();
                }
                case 3 -> {
                    createBtnMoveLeft(3, "<");
                    createLbl();
                }
                case 5 -> {
                    createBtnMoveLeft(5, "<");
                    createLbl();
                }
                case 0 -> {
                    createLbl();
                    createBtnMoveRight(1, ">");
                }
                case 2 -> {
                    createLbl();
                    createBtnMoveRight(3, ">");
                }
                case 4 -> {
                    createLbl();
                    createBtnMoveRight(5, ">");
                }
            }
        }
        for (int i = 0; i < 9; i++) {
            switch (i) {
                case 3 -> {
                    createBtnMoveUp(1, "^");
                }
                case 5 -> {
                    createBtnMoveUp(3, "^");
                }
                case 7 -> {
                    createBtnMoveUp(5, "^");
                }
                default -> {
                    createLbl();
                }
            }
        }
        JLabel label = new JLabel();
        label.setPreferredSize(new Dimension(100, 100));
        label.setBorder(BorderFactory.createEmptyBorder());
        tuileSupplementaire = label;
        add(label);
        setVisible(true);
    }

    @Override
    public void updateAllPlateau(Tuile[][] plateau, Tuile tuileSupplementaire) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                switch (plateau[i][j].getType()) {
                    case "L" -> createTuile(plateau[i][j].getOrientation(), tuileL, i, j);
                    case "I" -> createTuile(plateau[i][j].getOrientation(), tuileI, i, j);
                    default -> createTuile(plateau[i][j].getOrientation(), tuileT, i, j);
                }
            }
        }
        switch (tuileSupplementaire.getType()) {
            case "L" -> createTuileSupp(tuileSupplementaire.getOrientation(), tuileL, 10, 10);
            case "I" -> createTuileSupp(tuileSupplementaire.getOrientation(), tuileI, 10, 10);
            default -> createTuileSupp(tuileSupplementaire.getOrientation(), tuileT, 10, 10);
        }
    }

    @Override
    public void updateLigne(Tuile[][] plateau, Tuile tuileSupplementaire, int index) {
        for (int i = 0; i < 7; i++) {
            switch (plateau[index][i].getType()) {
                case "L" -> createTuile(plateau[index][i].getOrientation(), tuileL, index, i);
                case "I" -> createTuile(plateau[index][i].getOrientation(), tuileI, index, i);
                default -> createTuile(plateau[index][i].getOrientation(), tuileT, index, i);
            }
        }
        switch (tuileSupplementaire.getType()) {
            case "L" -> createTuileSupp(tuileSupplementaire.getOrientation(), tuileL, 10, 10);
            case "I" -> createTuileSupp(tuileSupplementaire.getOrientation(), tuileI, 10, 10);
            default -> createTuileSupp(tuileSupplementaire.getOrientation(), tuileT, 10, 10);
        }
    }

    @Override
    public void updateColonne(Tuile[][] plateau, Tuile tuileSupplementaire, int index) {
        for (int i = 0; i < 7; i++) {
            switch (plateau[i][index].getType()) {
                case "L" -> createTuile(plateau[i][index].getOrientation(), tuileL, i, index);
                case "I" -> createTuile(plateau[i][index].getOrientation(), tuileI, i, index);
                default -> createTuile(plateau[i][index].getOrientation(), tuileT, i, index);
            }
        }
        switch (tuileSupplementaire.getType()) {
            case "L" -> createTuileSupp(tuileSupplementaire.getOrientation(), tuileL, 10, 10);
            case "I" -> createTuileSupp(tuileSupplementaire.getOrientation(), tuileI, 10, 10);
            default -> createTuileSupp(tuileSupplementaire.getOrientation(), tuileT, 10, 10);
        }
    }

    private void createBtnMoveLeft(int index, String text) {
        JButton button = new JButton(text);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.addActionListener(e -> {
            controler.moveLeft(index);
        });
        add(button);
    }

    private void createBtnMoveRight(int index, String text) {
        JButton button = new JButton(text);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.addActionListener(e -> {
            controler.moveRight(index);
        });
        add(button);
    }

    private void createBtnMoveUp(int index, String text) {
        JButton button = new JButton(text);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.addActionListener(e -> {
            controler.moveUp(index);
        });
        add(button);
    }

    private void createBtnMoveDown(int index, String text) {
        JButton button = new JButton(text);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.addActionListener(e -> {
            controler.moveDown(index);
        });
        add(button);
    }

    private void createLbl() {
        JLabel label = new JLabel();
        label.setPreferredSize(new Dimension(100, 100));
        label.setBorder(BorderFactory.createEmptyBorder());
        add(label);
    }

    private void createTuile(int orientation, String imgPath, int i, int j) {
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
            case 1 -> img = rotateClockwise(img);
            case 2 -> {
                img = rotateClockwise(img);
                img = rotateClockwise(img);
            }
            case 3 -> {
                img = rotateClockwise(img);
                img = rotateClockwise(img);
                img = rotateClockwise(img);
            }
            default -> {
            }
        }
        if (img != null) {
            this.tuiles[i][j].setIcon(new ImageIcon(img.getScaledInstance(100, 100, Image.SCALE_SMOOTH)));
        }
        this.tuiles[i][j].setBorder(BorderFactory.createEmptyBorder());

        revalidate();
        repaint();
    }

    private void createTuileSupp(int orientation, String imgPath, int i, int j) {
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
            case 1 -> img = rotateClockwise(img);
            case 2 -> {
                img = rotateClockwise(img);
                img = rotateClockwise(img);
            }
            case 3 -> {
                img = rotateClockwise(img);
                img = rotateClockwise(img);
                img = rotateClockwise(img);
            }
            default -> {
            }
        }
        if (img != null) {
            this.tuileSupplementaire.setIcon(new ImageIcon(img.getScaledInstance(100, 100, Image.SCALE_SMOOTH)));
        }
        this.tuileSupplementaire.setBorder(BorderFactory.createEmptyBorder());
        revalidate();
        repaint();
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
