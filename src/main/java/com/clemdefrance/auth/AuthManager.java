package com.clemdefrance.auth;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.litarvan.openauth.microsoft.MicrosoftAuthResult;
import fr.litarvan.openauth.microsoft.MicrosoftAuthenticator;

import java.io.*;

public class AuthManager {
    private final File credentialsFile;
    private final Gson gson;
    private MicrosoftAuthResult currentSession;

    public AuthManager(File launcherFolder) {
        this.credentialsFile = new File(launcherFolder, "credentials.json");
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public boolean autoLogin() {
        if(!credentialsFile.exists()) {
            return false;
        }

        try(Reader reader = new FileReader(credentialsFile)){
            AuthInfo info = gson.fromJson(reader, AuthInfo.class);
            if(info == null || info.getRefreshToken() == null) {
                return false;
            }

            System.out.println("Tentative de connexion au compte de " + info.getUsername());

            MicrosoftAuthenticator authenticator = new MicrosoftAuthenticator();
            this.currentSession = authenticator.loginWithRefreshToken(info.getRefreshToken());

            saveCredentials(currentSession);
            return true;
        } catch(Exception e) {
            System.err.println("Échec de la connexion automatique (Token expiré ou invalide) : " + e.getMessage());
            credentialsFile.delete();
            return false;
        }
    }

    public void manualLogin() throws Exception {
        MicrosoftAuthenticator authenticator = new MicrosoftAuthenticator();

        this.currentSession = authenticator.loginWithAsyncWebview().get();

        saveCredentials(currentSession);
    }

    private void saveCredentials(MicrosoftAuthResult result) throws IOException {
        AuthInfo info = new AuthInfo(result.getProfile().getName(), result.getProfile().getId(), result.getRefreshToken());
        try(Writer writer = new FileWriter(credentialsFile)) {
            gson.toJson(info, writer);
            System.out.println("Session de " + info.getUsername() + " enregistrée avec succès.");
        }
    }

    public void logout() {
        if(credentialsFile.exists()) {
            credentialsFile.delete();
        }
        this.currentSession = null;
        System.out.println("Déconnexion réussie.");
    }

    public MicrosoftAuthResult getCurrentSession() {
        return currentSession;
    }
}
