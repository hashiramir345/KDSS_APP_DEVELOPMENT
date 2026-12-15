package com.kdss.portal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private SessionManager sessionManager;
    private RadioGroup rgRole;
    private EditText etUserId;
    private EditText etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sessionManager = new SessionManager(this);

        // If already logged in, route directly to the authenticated portal
        if (sessionManager.isLoggedIn()) {
            navigateToRolePortal(sessionManager.getUserRole());
            return;
        }

        setContentView(R.layout.activity_login);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content),(v,i)->{androidx.core.graphics.Insets b=i.getInsets(androidx.core.view.WindowInsetsCompat.Type.systemBars()|androidx.core.view.WindowInsetsCompat.Type.ime()|androidx.core.view.WindowInsetsCompat.Type.displayCutout());v.setPadding(b.left,b.top,b.right,b.bottom);return i;});

        rgRole = findViewById(R.id.rgRoleSelection);
        etUserId = findViewById(R.id.etLoginUserId);
        etPassword = findViewById(R.id.etLoginPassword);
        Button btnLogin = findViewById(R.id.btnLoginSubmit);

        // Pre-select role if passed from welcome screen
        String preSelectedRole = getIntent().getStringExtra("selected_role");
        if (preSelectedRole != null) {
            if (preSelectedRole.equals(SessionManager.ROLE_PARENT)) {
                rgRole.check(R.id.rbParent);
            } else if (preSelectedRole.equals(SessionManager.ROLE_STUDENT)) {
                RadioButton rb = findViewById(R.id.rbStudent);
                if (rb != null) rb.setChecked(true);
            } else if (preSelectedRole.equals(SessionManager.ROLE_TEACHER)) {
                RadioButton rb = findViewById(R.id.rbTeacher);
                if (rb != null) rb.setChecked(true);
            } else if (preSelectedRole.equals(SessionManager.ROLE_ADMIN)) {
                RadioButton rb = findViewById(R.id.rbAdmin);
                if (rb != null) rb.setChecked(true);
            }
        }

        rgRole.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbParent) {
                etUserId.setHint("Campus ID");
            } else if (checkedId == R.id.rbStudent) {
                etUserId.setHint("Campus ID or email");
            } else if (checkedId == R.id.rbTeacher) {
                etUserId.setHint("Campus ID or email");
            } else if (checkedId == R.id.rbAdmin) {
                etUserId.setHint("Campus ID or email");
            }
        });

        btnLogin.setOnClickListener(v -> {
            String role = getSelectedRole();
            String userId = etUserId.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (userId.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter both Campus ID/Email and Password.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (sessionManager.authenticateAndSave(role, userId, password)) {
                Toast.makeText(this, "Welcome " + sessionManager.getUserName() + "!", Toast.LENGTH_SHORT).show();
                navigateToRolePortal(role);
            } else {
                Toast.makeText(this, "Invalid credentials for " + role + " role.", Toast.LENGTH_LONG).show();
            }
        });
    }

    private String getSelectedRole() {
        int checkedId = rgRole.getCheckedRadioButtonId();
        RadioButton selected = findViewById(checkedId);
        return selected != null ? selected.getText().toString() : SessionManager.ROLE_STUDENT;
    }

    private void navigateToRolePortal(String role) {
        Intent intent = new Intent(this, PortalActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
