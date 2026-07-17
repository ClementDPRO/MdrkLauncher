package com.clemdefrance.auth;

public class AuthInfo {
    private final String username;
    private final String uuid;
    private final String refreshToken;

    public AuthInfo(String username, String uuid, String refreshToken) {
        this.refreshToken = refreshToken;
        this.username = username;
        this.uuid = uuid;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public String getUsername() {
        return username;
    }

    public String getUuid() {
        return uuid;
    }
}
