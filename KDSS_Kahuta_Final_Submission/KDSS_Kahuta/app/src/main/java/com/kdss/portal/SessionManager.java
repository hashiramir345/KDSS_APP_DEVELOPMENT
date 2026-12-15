package com.kdss.portal;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "KDSSAuthPrefs";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USER_ROLE = "userRole";
    private static final String KEY_USER_ID = "userId";
    private static final String KEY_USER_NAME = "userName";

    public static final String ROLE_PARENT = "Parent";
    public static final String ROLE_STUDENT = "Student";
    public static final String ROLE_TEACHER = "Teacher";
    public static final String ROLE_ADMIN = "Admin";

    private final SharedPreferences prefs;
    private final SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    public boolean authenticateAndSave(String role, String userId, String password) {
        if (role == null || userId == null || password == null) return false;

        String cleanId = userId.trim();
        String cleanPass = password.trim();

        if (ROLE_PARENT.equals(role) && cleanId.equalsIgnoreCase("parent") && cleanPass.equals("parent123")) {
            saveSession(ROLE_PARENT, "parent", "Parent");
            return true;
        }
        if (ROLE_STUDENT.equals(role)) {
            if ((cleanId.equalsIgnoreCase("student@kdss.edu.pk") || cleanId.equalsIgnoreCase("STU-101"))
                    && cleanPass.equals("student123")) {
                saveSession(ROLE_STUDENT, cleanId, "Student (Grade 10-A)");
                return true;
            }
        } else if (ROLE_TEACHER.equals(role)) {
            if ((cleanId.equalsIgnoreCase("teacher@kdss.edu.pk") || cleanId.equalsIgnoreCase("TCH-201"))
                    && cleanPass.equals("teacher123")) {
                saveSession(ROLE_TEACHER, cleanId, "Teacher");
                return true;
            }
        } else if (ROLE_ADMIN.equals(role)) {
            if ((cleanId.equalsIgnoreCase("admin@kdss.edu.pk") || cleanId.equalsIgnoreCase("ADM-001"))
                    && cleanPass.equals("admin123")) {
                saveSession(ROLE_ADMIN, cleanId, "Principal Office Admin");
                return true;
            }
        }
        return false;
    }

    private void saveSession(String role, String userId, String userName) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putString(KEY_USER_ROLE, role);
        editor.putString(KEY_USER_ID, userId);
        editor.putString(KEY_USER_NAME, userName);
        editor.apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public String getUserRole() {
        return prefs.getString(KEY_USER_ROLE, "");
    }

    public String getUserId() {
        return prefs.getString(KEY_USER_ID, "");
    }

    public String getUserName() {
        return prefs.getString(KEY_USER_NAME, "KDSS User").replace("Demo ", "");
    }

    public void logout() {
        editor.clear();
        editor.apply();
    }
}
