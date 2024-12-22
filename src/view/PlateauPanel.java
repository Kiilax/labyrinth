package view;

import controler.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;
import javax.swing.*;
import model.*;

public class PlateauPanel extends JPanel implements PlateauObserver {
    private BufferedImage tuileL = null;
    private BufferedImage tuileI = null;
    private BufferedImage tuileT = null;
    private BufferedImage[][] tuilesImage = new BufferedImage[7][7];

    private final Controler controler;

    private JLabel[][] tuiles = new JLabel[7][7];
    private JLabel tuileSupplementaire = new JLabel();

    private Position[] joueursPositions = new Position[4];

    public PlateauPanel(Controler controler) {
        super();
        this.controler = controler;
        setBackground(Color.GRAY);
        setSize(600, 600);
        setLocation(0, 0);
        setLayout(new GridLayout(9, 9));
        setVisible(false);

        try {
            tuileL = ImageIO.read(new File("src/view/img/tuile_angle.png"));
            tuileI = ImageIO.read(new File("src/view/img/tuile_line.png"));
            tuileT = ImageIO.read(new File("src/view/img/tuile_T.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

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
        for (int ligne = 0; ligne < 7; ligne++) {
            for (int colonne = 0; colonne < 7; colonne++) {
                JLabel label = new JLabel();
                label.setPreferredSize(new Dimension(66, 66));
                label.setBorder(BorderFactory.createEmptyBorder());
                tuiles[ligne][colonne] = label;
                add(label);
            }
            switch (ligne) {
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
        for (int colonne = 0; colonne < 9; colonne++) {
            switch (colonne) {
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
        label.setPreferredSize(new Dimension(66, 66));
        label.setBorder(BorderFactory.createEmptyBorder());
        tuileSupplementaire = label;
        add(label);
        setVisible(true);
    }

    @Override
    /**
     * Met à jour le plateau de jeu
     */
    public void updateAllPlateau(Tuile[][] plateau, Tuile tuileSupplementaire) {
        for (int ligne = 0; ligne < 7; ligne++) {
            for (int colonne = 0; colonne < 7; colonne++) {
                switch (plateau[ligne][colonne].getType()) {
                    case "L" -> createTuile(plateau[ligne][colonne], tuileL, colonne, ligne);
                    case "I" -> createTuile(plateau[ligne][colonne], tuileI, colonne, ligne);
                    case "T" -> createTuile(plateau[ligne][colonne], tuileT, colonne, ligne);
                    default -> System.err.println("Type de tuile inconnu");
                }
            }
        }
        switch (tuileSupplementaire.getType()) {
            case "L" -> createTuileSupp(tuileSupplementaire, tuileL);
            case "I" -> createTuileSupp(tuileSupplementaire, tuileI);
            case "T" -> createTuileSupp(tuileSupplementaire, tuileT);
            default -> System.err.println("Type de tuile inconnu");
        }
    }

    @Override
    /**
     * Met à jour une ligne du plateau de jeu
     */
    public void updateLigne(Tuile[][] plateau, Tuile tuileSupplementaire, int index) {
        for (int colonne = 0; colonne < 7; colonne++) {
            switch (plateau[index][colonne].getType()) {
                case "L" -> createTuile(plateau[index][colonne], tuileL, colonne, index);
                case "I" -> createTuile(plateau[index][colonne], tuileI, colonne, index);
                default -> createTuile(plateau[index][colonne], tuileT, colonne, index);
            }
        }
        switch (tuileSupplementaire.getType()) {
            case "L" -> createTuileSupp(tuileSupplementaire, tuileL);
            case "I" -> createTuileSupp(tuileSupplementaire, tuileI);
            default -> createTuileSupp(tuileSupplementaire, tuileT);
        }
    }

    @Override
    /**
     * Met à jour une colonne du plateau de jeu
     */
    public void updateColonne(Tuile[][] plateau, Tuile tuileSupplementaire, int index) {
        for (int ligne = 0; ligne < 7; ligne++) {
            switch (plateau[ligne][index].getType()) {
                case "L" -> createTuile(plateau[ligne][index], tuileL, index, ligne);
                case "I" -> createTuile(plateau[ligne][index], tuileI, index, ligne);
                default -> createTuile(plateau[ligne][index], tuileT, index, ligne);
            }
        }
        switch (tuileSupplementaire.getType()) {
            case "L" -> createTuileSupp(tuileSupplementaire, tuileL);
            case "I" -> createTuileSupp(tuileSupplementaire, tuileI);
            default -> createTuileSupp(tuileSupplementaire, tuileT);
        }
    }

    @Override
    /**
     * Met à jour la position d'un joueur
     */
    public void updatePlayerPosition(Position oldPosition, Position position, String nom) {
        BufferedImage img = null;
        if (oldPosition != null) {
            img = tuilesImage[oldPosition.getLigne()][oldPosition.getColonne()];
            tuiles[oldPosition.getLigne()][oldPosition.getColonne()].setIcon(
                    new ImageIcon(img.getScaledInstance(66, 66, Image.SCALE_SMOOTH)));
            tuiles[oldPosition.getLigne()][oldPosition.getColonne()].setBorder(BorderFactory.createEmptyBorder());
        }

        switch (nom) {
            case "J1":
                joueursPositions[0] = position;
                break;
            case "J2":
                joueursPositions[1] = position;
                break;
            case "J3":
                joueursPositions[2] = position;
                break;
            case "J4":
                joueursPositions[3] = position;
                break;
            default:
                break;
        }
        for (int i = 0; i < 4; i++) {
            if (joueursPositions[i] != null) {
                createPlayerIcon(joueursPositions[i], "J" + (i + 1));
            }
        }
    }

    /**
     * Met à jour la tuile supplémentaire
     */
    public void updateTuileSupp(Tuile tuileSupplementaire) {
        switch (tuileSupplementaire.getType()) {
            case "L" -> createTuileSupp(tuileSupplementaire, tuileL);
            case "I" -> createTuileSupp(tuileSupplementaire, tuileI);
            default -> createTuileSupp(tuileSupplementaire, tuileT);
        }
    }

    /**
     * Mets l'icon du joueur sur la tuile
     * 
     * @param position position du joueur
     * @param nom      nom du joueur
     */
    private void createPlayerIcon(Position position, String nom) {
        BufferedImage img = tuilesImage[position.getLigne()][position.getColonne()];
        try {
            img = merge(img, "src/view/img/players/" + nom + ".png");
        } catch (IOException e) {
            e.printStackTrace();
        }
        tuiles[position.getLigne()][position.getColonne()].setIcon(
                new ImageIcon(img.getScaledInstance(66, 66, Image.SCALE_SMOOTH)));
        tuiles[position.getLigne()][position.getColonne()].setBorder(BorderFactory.createEmptyBorder());
    }

    /**
     * Crée un bouton pour déplacer une tuile vers la gauche
     * 
     * @param index index de la tuile
     * @param text  texte du bouton
     */
    private void createBtnMoveLeft(int index, String text) {
        JButton button = new JButton(text);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.addActionListener(e -> {
            controler.moveLeft(index);
        });
        add(button);
    }

    /**
     * Crée un bouton pour déplacer une tuile vers la droite
     * 
     * @param index index de la tuile
     * @param text  texte du bouton
     */
    private void createBtnMoveRight(int index, String text) {
        JButton button = new JButton(text);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.addActionListener(e -> {
            controler.moveRight(index);
        });
        add(button);
    }

    /**
     * Crée un bouton pour déplacer une tuile vers le haut
     * 
     * @param index index de la tuile
     * @param text  texte du bouton
     */
    private void createBtnMoveUp(int index, String text) {
        JButton button = new JButton(text);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.addActionListener(e -> {
            controler.moveUp(index);
        });
        add(button);
    }

    /**
     * Crée un bouton pour déplacer une tuile vers le bas
     * 
     * @param index index de la tuile
     * @param text  texte du bouton
     */
    private void createBtnMoveDown(int index, String text) {
        JButton button = new JButton(text);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.addActionListener(e -> {
            controler.moveDown(index);
        });
        add(button);
    }

    /**
     * Crée un label vide
     */
    private void createLbl() {
        JLabel label = new JLabel();
        label.setPreferredSize(new Dimension(66, 66));
        label.setBorder(BorderFactory.createEmptyBorder());
        add(label);
    }

    /**
     * Crée une tuile sur le plateau de jeu
     * 
     * @param tuile   tuile à créer
     * @param img     image de la tuile
     * @param colonne colonne
     * @param ligne   ligne
     */
    private void createTuile(Tuile tuile, BufferedImage img, int colonne, int ligne) {
        try {
            if (tuile.getTresor() != null)
                img = merge(img, "src/view/img/tresors/" + tuile.getTresor() + ".png");
        } catch (IOException e) {
            e.printStackTrace();
        }

        switch (tuile.getOrientation()) {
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
            tuilesImage[ligne][colonne] = img;
            this.tuiles[ligne][colonne].setIcon(new ImageIcon(img.getScaledInstance(66, 66, Image.SCALE_SMOOTH)));
        }
        this.tuiles[ligne][colonne].setBorder(BorderFactory.createEmptyBorder());

        revalidate();
        repaint();
    }

    /**
     * Crée une tuile supplémentaire
     * 
     * @param tuile tuile à créer
     * @param img   image de la tuile
     */
    private void createTuileSupp(Tuile tuile, BufferedImage img) {
        try {
            if (tuile.getTresor() != null)
                img = merge(img, "src/view/img/tresors/" + tuile.getTresor() + ".png");
        } catch (IOException e) {
            e.printStackTrace();
        }

        switch (tuile.getOrientation()) {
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
            this.tuileSupplementaire.setIcon(new ImageIcon(img.getScaledInstance(66, 66, Image.SCALE_SMOOTH)));
        }
        this.tuileSupplementaire.setBorder(BorderFactory.createEmptyBorder());
        revalidate();
        repaint();
    }

    /**
     * Tourne l'image de 90° dans le sens des aiguilles d'une montre
     * 
     * @param original Image à tourner
     * @return Image tournée
     * @throws IllegalArgumentException
     */
    private static BufferedImage rotateClockwise(final BufferedImage original) throws IllegalArgumentException {
        return rotate(original, 0.5 * Math.PI);
    }

    /**
     * Tourne l'image d'un angle donné
     * 
     * @param original Image à tourner
     * @param angle    Angle de rotation
     * @return Image tournée
     * @throws IllegalArgumentException
     */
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

    /**
     * Fusionne une image avec une ou plusieurs images
     * 
     * @param oldImage        Image de base
     * @param foregroundPaths Chemins des images à fusionner
     * @return Image fusionnée
     * @throws IOException
     */
    private static BufferedImage merge(BufferedImage oldImage, String... foregroundPaths) throws IOException {
        BufferedImage mergedImage = new BufferedImage(oldImage.getWidth(), oldImage.getHeight(),
                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = mergedImage.createGraphics();
        g2d.drawImage(oldImage, 0, 0, null);
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER));
        for (String path : foregroundPaths) {
            BufferedImage image2 = ImageIO.read(new File(path));
            g2d.drawImage(image2, 0, 0, null);
        }
        g2d.dispose();
        return mergedImage;
    }
}
