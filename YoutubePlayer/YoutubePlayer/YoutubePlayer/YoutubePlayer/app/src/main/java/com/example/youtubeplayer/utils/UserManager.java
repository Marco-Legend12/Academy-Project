package com.example.youtubeplayer.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class UserManager {

    private final SharedPreferences prefs;
    private static final String PREFS_NAME = "user_prefs";

    public UserManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public void register(String name, String email, String password) {
        prefs.edit()
                .putString("name", name)
                .putString("email", email)
                .putString("password", password)
                .apply();
    }

    public boolean login(String email, String password) {
        String savedEmail = prefs.getString("email", null);
        String savedPassword = prefs.getString("password", null);
        if (email.equals(savedEmail) && password.equals(savedPassword)) {
            prefs.edit().putBoolean("logged_in", true).apply();
            return true;
        }
        return false;
    }

    public void logout() {
        prefs.edit().putBoolean("logged_in", false).apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean("logged_in", false);
    }

    public String getName() {
        return prefs.getString("name", "");
    }

    public String getEmail() {
        return prefs.getString("email", "");
    }

    public void update(String name, String email, String password) {
        prefs.edit()
                .putString("name", name)
                .putString("email", email)
                .putString("password", password)
                .apply();
    }
}

