package com.clemdefrance.screen;

import javax.swing.*;

public class LauncherFrame extends javax.swing.JFrame {

    public LauncherFrame() {
        setTitle("MDRK2 Launcher");
        setSize(1270, 720);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setContentPane(new LauncherPanel());
        setResizable(false);
        setVisible(true);
    }
}