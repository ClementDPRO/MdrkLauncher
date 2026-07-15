package com.clemdefrance.screen;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class LauncherPanel extends javax.swing.JPanel {
    private Image background;

    public LauncherPanel() {
        loadBackground();
    }

    private void loadBackground() {
        String assetPath = "/assets/textures/background.png";
        try {
            InputStream is = getClass().getResourceAsStream(assetPath);
            if (is == null) {
                throw new IOException("Cannot find this asset: " + assetPath);
            }
            this.background = ImageIO.read(is);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Erreur lors du chargement d'un asset");
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (background != null) {
            g.drawImage(background, 0, 0, this.getWidth(), this.getHeight(), this);
        } else {
            try {
                throw new FileNotFoundException("File not found: background.png");
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }
}