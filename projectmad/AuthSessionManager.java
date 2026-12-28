package com.um.projectmad;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.Locale;

public class AuthSessionManager {

    private static final String PREF_NAME = "ecopulse_auth_prefs";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";
    private static final String KEY_DARK_MODE = "dark_mode_enabled";
    private static final String KEY_ACTIVE_EMAIL = "active_email";
    private static final String KEY_FULL_NAME = "full_name";
    private static final String KEY_MATRIC_NO = "matric_no";
    private static final String KEY_FACULTY = "faculty";

    private final SharedPreferences prefs;

    public AuthSessionManager(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean isValidUmEmail(String email) {
        if (email == null) return false;
        String lower = email.trim().toLowerCase(Locale.ROOT);
        return lower.endsWith("@siswa.um.edu.my") || lower.endsWith("@um.edu.my");
    }

    public boolean isUserRegistered(String email) {
        if (email == null) return false;
        String key = userKey(email);
        return prefs.contains(key + "_password");
    }

    public boolean registerUser(String fullName, String matricNo, String faculty, String email, String password) {
        if (!isValidUmEmail(email) || isUserRegistered(email)) {
            return false;
        }
        String key = userKey(email);
        prefs.edit()
                .putString(key + "_name", fullName.trim())
                .putString(key + "_matric", matricNo.trim())
                .putString(key + "_faculty", faculty.trim())
                .putString(key + "_password", password)
                .apply();
        return true;
    }

    public boolean authenticate(String email, String password) {
        if (!isValidUmEmail(email)) return false;
        String key = userKey(email);
        String savedPassword = prefs.getString(key + "_password", null);
        if (savedPassword == null || !savedPassword.equals(password)) {
            return false;
        }

        prefs.edit()
                .putBoolean(KEY_IS_LOGGED_IN, true)
                .putString(KEY_ACTIVE_EMAIL, email.trim().toLowerCase(Locale.ROOT))
                .putString(KEY_FULL_NAME, prefs.getString(key + "_name", "UM Member"))
                .putString(KEY_MATRIC_NO, prefs.getString(key + "_matric", "-"))
                .putString(KEY_FACULTY, prefs.getString(key + "_faculty", "FSKTM"))
                .apply();
        return true;
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public void logout() {
        prefs.edit()
                .putBoolean(KEY_IS_LOGGED_IN, false)
                .remove(KEY_ACTIVE_EMAIL)
                .apply();
    }

    public boolean isDarkModeEnabled() {
        return prefs.getBoolean(KEY_DARK_MODE, false);
    }

    public void setDarkModeEnabled(boolean enabled) {
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply();
    }

    public String getActiveEmail() {
        return prefs.getString(KEY_ACTIVE_EMAIL, "");
    }

    public String getFullName() {
        return prefs.getString(KEY_FULL_NAME, "UM Member");
    }

    public String getMatricNo() {
        return prefs.getString(KEY_MATRIC_NO, "-");
    }

    public String getFaculty() {
        return prefs.getString(KEY_FACULTY, "FSKTM");
    }

    public void updateProfile(String fullName, String matricNo, String faculty) {
        String email = getActiveEmail();
        prefs.edit()
                .putString(KEY_FULL_NAME, fullName.trim())
                .putString(KEY_MATRIC_NO, matricNo.trim())
                .putString(KEY_FACULTY, faculty.trim())
                .apply();

        if (!email.isEmpty()) {
            String key = userKey(email);
            prefs.edit()
                    .putString(key + "_name", fullName.trim())
                    .putString(key + "_matric", matricNo.trim())
                    .putString(key + "_faculty", faculty.trim())
                    .apply();
        }
    }

    private String userKey(String email) {
        return "user_" + email.trim().toLowerCase(Locale.ROOT);
    }
}