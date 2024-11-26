package view;

import modele.Observer;

import javax.swing.*;
import java.awt.*;

public class Affichage extends JFrame implements Observer {
    public Affichage() {
    }

    @Override
    public void update() {
        JFrame frame = new JFrame("My Awesome Window");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(666, 360);
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.decode("#1e1e1e"));

        JButton down = new JButton("Down");
        down.setBounds(489, 247, 56, 30);
        down.setBackground(Color.decode("#2e2e2e"));
        down.setForeground(Color.decode("#D9D9D9"));
        // down.setFont(CustomFontLoader.loadFont("./resources/fonts/Lato.ttf", 14));
        // down.setBorder(new RoundedBorder(4, Color.decode("#979797"), 1));
        down.setFocusPainted(false);
        // OnClickEventHelper.setOnClickColor(down, Color.decode("#232323"),
        // Color.decode("#2e2e2e"));
        panel.add(down);

        JButton up = new JButton("Up");
        up.setBounds(489, 220, 56, 29);
        up.setBackground(Color.decode("#2e2e2e"));
        up.setForeground(Color.decode("#D9D9D9"));
        // up.setFont(CustomFontLoader.loadFont("./resources/fonts/Lato.ttf", 14));
        // up.setBorder(new RoundedBorder(4, Color.decode("#979797"), 1));
        up.setFocusPainted(false);
        // OnClickEventHelper.setOnClickColor(up, Color.decode("#232323"),
        // Color.decode("#2e2e2e"));
        panel.add(up);

        JButton left = new JButton("Left");
        left.setBounds(436, 235, 51, 31);
        left.setBackground(Color.decode("#2e2e2e"));
        left.setForeground(Color.decode("#D9D9D9"));
        // left.setFont(CustomFontLoader.loadFont("./resources/fonts/Lato.ttf", 14));
        // left.setBorder(new RoundedBorder(4, Color.decode("#979797"), 1));
        left.setFocusPainted(false);
        // OnClickEventHelper.setOnClickColor(left, Color.decode("#232323"),
        // Color.decode("#2e2e2e"));
        panel.add(left);

        JButton right = new JButton("Right");
        right.setBounds(545, 234, 59, 28);
        right.setBackground(Color.decode("#2e2e2e"));
        right.setForeground(Color.decode("#D9D9D9"));
        // right.setFont(CustomFontLoader.loadFont("./resources/fonts/Lato.ttf", 14));
        // right.setBorder(new RoundedBorder(4, Color.decode("#979797"), 1));
        right.setFocusPainted(false);
        // OnClickEventHelper.setOnClickColor(right, Color.decode("#232323"),
        // Color.decode("#2e2e2e"));
        panel.add(right);

        frame.add(panel);
        frame.setVisible(true);
    }

}
