package com.clemdefrance.screen;

import java.awt.*;
import java.io.IOException;
import java.io.InputStream;

public class FontLoader {
    private static Font customFont;

    public static Font getFont(float size) {
        if (customFont == null) {
            try {
                InputStream is = FontLoader.class.getResourceAsStream("/assets/fonts/Yuyu-Regular.ttf");
                if (is == null) {
                    throw new IOException("Fichier de police introuvable.");
                }

                customFont = Font.createFont(Font.TRUETYPE_FONT, is);

                GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
                ge.registerFont(customFont);

            } catch (FontFormatException | IOException e) {
                e.printStackTrace();
                System.err.println("Impossible de charger la police personnalisée. Utilisation de la police par défaut.");
                return new Font("Segoe UI", Font.BOLD, (int) size);
            }
        }
        return customFont.deriveFont(size);
    }
}
