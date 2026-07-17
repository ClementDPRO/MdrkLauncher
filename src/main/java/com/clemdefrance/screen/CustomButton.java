package com.clemdefrance.screen;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.io.InputStream;

public class CustomButton extends JButton {
    private Image buttonImage;
    private Image hoverImage;
    private Image imageWho;

    public CustomButton(String text, int x, int y) {
        super(text);

        try {
            InputStream is = getClass().getResourceAsStream("/assets/textures/button.png");
            InputStream isI = getClass().getResourceAsStream("/assets/textures/buttonhover.png");
            if (is == null || isI == null) {
                throw new IOException("Impossible de trouver la texture du bouton.");
            }
            this.buttonImage = ImageIO.read(is);
            this.hoverImage = ImageIO.read(isI);
        } catch (IOException e) {
            e.printStackTrace();
        }

        imageWho = buttonImage;

        int buttonWidth = 250; //largeur
        int buttonHeight = 50; //hauteur
        setBounds(x - (buttonWidth / 2), y - (buttonHeight / 2), buttonWidth, buttonHeight);

        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);

        setForeground(Color.WHITE);
        setFont(new Font("Arial", Font.BOLD, 16));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                imageWho = hoverImage;
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); // Curseur "main" au survol
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                imageWho = buttonImage;
                setCursor(Cursor.getDefaultCursor());
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (imageWho != null) {
            g.drawImage(imageWho, 0, 0, getWidth(), getHeight(), this);
        }

        super.paintComponent(g);
    }
}