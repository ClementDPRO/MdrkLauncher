package com.clemdefrance.screen;

import com.clemdefrance.Main;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class LauncherPanel extends javax.swing.JPanel {
    private Image background;
    private CustomButton LaunchGame;
    private CustomButton microsoft;
    private CustomButton options;
    private CustomButton quit;


    public LauncherPanel() {
        loadBackground();
        String text;
        setLayout(null);
        if(Main.isconnect()) {
            text = "connecté!";
        } else {
            text = "connexion...";
        }
        LaunchGame = new CustomButton("Lancer le jeu", 635, 250);
        microsoft = new CustomButton(text, 1125, 35);
        options = new CustomButton("Options", 635, 350);
        quit = new CustomButton("Quit", 635, 450);
        add(new Title("Mdkr2 Launcher",1270 / 2, 80 ));

        add(LaunchGame);
        add(microsoft);
        add(options);
        add(quit);

        quit.addActionListener(e -> {
            System.exit(0);
        });

        microsoft.addActionListener(e -> {
            microsoftlogin();
        });
    }

    private void microsoftlogin() {
        if(!Main.isconnect()) {
            try {
                Main.getAuthManager().manualLogin();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            } else {
            //
        }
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


class Title extends JLabel {
    public Title(String text, int x, int y) {
        super(text, SwingConstants.CENTER);

        setFont(FontLoader.getFont(75F));

        setForeground(Color.WHITE);

        int titleWidth = 700;
        int titleHeight = 300;

        setBounds(x - (titleWidth / 2), y - (titleHeight / 2), titleWidth, titleHeight);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        super.paintComponent(g);
    }

}