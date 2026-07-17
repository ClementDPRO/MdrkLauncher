package com.clemdefrance;

import com.clemdefrance.auth.AuthManager;
import com.clemdefrance.screen.LauncherFrame;

import java.io.File;
import java.nio.file.Paths;

public class Main {


    private static File file;
    private static File launcherFolder;
    private static AuthManager authManager;

    public static boolean isconnect() {
        return authManager.autoLogin();
    }

    public static void main(String[] args) {
        initFolders();
        authManager = new AuthManager(launcherFolder);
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

            launcherFolder = new File(file, "launcher");
            File gameCreated = new File(file, "game");
            File binaryCreate = new File(file, "binaries");

            launcherFolder.mkdirs();
            gameCreated.mkdirs();
            binaryCreate.mkdirs();


            System.out.println("Arborescence du launcher créée avec succès dans : " + file.getAbsolutePath());
        } else {
            System.out.println("Le dossier du launcher existe déjà : " + file.getAbsolutePath());
        }
    }

    public static AuthManager getAuthManager() {
        return authManager;
    }

    public static File getLauncherFolder() {
        return launcherFolder;
    }
}