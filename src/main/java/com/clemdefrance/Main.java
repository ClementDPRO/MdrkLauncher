package com.clemdefrance;

import com.clemdefrance.screen.LauncherFrame;

import java.io.File;
import java.nio.file.Paths;

public class Main {


    private static File file;

    public static void main(String[] args) {
        initFolders();
        LauncherFrame frame = new LauncherFrame();
    }

    private static String getOs() {
        return System.getProperty("os.name").toLowerCase();
    }

    private static void initFolders() {
        String os = getOs();
        String basePath;

        if (os.contains("win")) {
            basePath = System.getenv("APPDATA");
        } else if (os.contains("mac")) {
            basePath = Paths.get(System.getProperty("user.home"), "Library", "Application Support").toString();
        } else {
            basePath = Paths.get(System.getProperty("user.home"), ".config").toString();
        }

        file = new File(basePath, ".mdrk2launcher");

        if (!file.exists()) {
            if (!file.mkdirs()) {
                throw new FolderDoesntCreateException("Le dossier principal du launcher n'a pas pu être créé.");
            }

            boolean launcherCreated = new File(file, "launcher").mkdirs();
            boolean gameCreated = new File(file, "game").mkdirs();
            boolean binaryCreate = new File(file, "binaries").mkdirs();


            if (!launcherCreated || !gameCreated) {
                throw new FolderDoesntCreateException("Impossible de créer les sous-dossiers 'launcher' ou 'game'.");
            }

            System.out.println("Arborescence du launcher créée avec succès dans : " + file.getAbsolutePath());
        } else {
            System.out.println("Le dossier du launcher existe déjà : " + file.getAbsolutePath());
        }
    }
}