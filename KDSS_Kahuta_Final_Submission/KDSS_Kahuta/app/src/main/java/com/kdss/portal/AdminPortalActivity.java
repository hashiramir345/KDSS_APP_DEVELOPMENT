package com.kdss.portal;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdminPortalActivity extends AppCompatActivity {

    private GeminiHelper geminiHelper;
    private SessionManager sessionManager;
    private String latestNoticeText = "Annual Sports & Science Fair next week. All students and faculty are requested to participate.";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        sessionManager = new SessionManager(this);
        String currentRole = sessionManager.getUserRole();
        if (!sessionManager.isLoggedIn() || !(SessionManager.ROLE_ADMIN.equals(currentRole))) {
            Toast.makeText(this, "Unauthorized access. Please sign in with valid role.", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return;
        }
        setContentView(R.layout.activity_admin_portal);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Admin Portal");
            getSupportActionBar().setSubtitle("Offline sample data • No live school records");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        geminiHelper = new GeminiHelper();

        EditText etNoticePoints = findViewById(R.id.etNoticePoints);
        Button btnGenerateNoticeAI = findViewById(R.id.btnGenerateNoticeAI);
        ProgressBar pbAdminAI = findViewById(R.id.pbAdminAI);
        TextView tvDetails = findViewById(R.id.tvAdminFeatureDetails);

        Button btnStudents = findViewById(R.id.btnManageStudents);
        Button btnTeachers = findViewById(R.id.btnManageTeachers);
        Button btnFees = findViewById(R.id.btnFeeManagement);
        Button btnNotice = findViewById(R.id.btnPublishNotice);

        // AI Notice Generator Action
        btnGenerateNoticeAI.setOnClickListener(v -> {
            String points = etNoticePoints.getText().toString().trim();
            if (points.isEmpty()) {
                Toast.makeText(this, "Please enter key points for the notice first.", Toast.LENGTH_SHORT).show();
                return;
            }

            String prompt = "You are the Principal's office assistant at KDSS (KDSS Smart Campus System). Write a formal, polite, and clear school/college official circular/notice based on these key points: " + points;

            btnGenerateNoticeAI.setEnabled(false);
            pbAdminAI.setVisibility(View.VISIBLE);
            tvDetails.setText("AI is drafting your official KDSS circular...");

            geminiHelper.askAI(prompt, new GeminiHelper.AIResponseCallback() {
                @Override
                public void onSuccess(String reply) {
                    runOnUiThread(() -> {
                        pbAdminAI.setVisibility(View.GONE);
                        btnGenerateNoticeAI.setEnabled(true);
                        latestNoticeText = reply;
                        tvDetails.setText("Official AI-Generated Notice:\n\n" + reply);
                    });
                }

                @Override
                public void onError(String error) {
                    runOnUiThread(() -> {
                        pbAdminAI.setVisibility(View.GONE);
                        btnGenerateNoticeAI.setEnabled(true);
                        tvDetails.setText("AI Error: " + error);
                    });
                }
            });
        });

        // Standard Admin Portal Features
        btnStudents.setOnClickListener(v ->
                tvDetails.setText("Student Records:\n• Total Enrolled: 1,240 Students\n• New Admissions (2026): 145\n• Active Sections: 32"));

        btnTeachers.setOnClickListener(v ->
                tvDetails.setText("Faculty & Staff:\n• Teaching Staff: 68\n• Admin & Support: 22\n• Present Today: 88 / 90"));

        btnFees.setOnClickListener(v ->
                tvDetails.setText("Accounts & Fee Summary:\n• Monthly Collection: 91% Completed\n• Pending Vouchers: 112 Students"));

        btnNotice.setOnClickListener(v ->
                tvDetails.setText("Sample notice preview (not published):\n\n" + latestNoticeText));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_portal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_logout) {
            sessionManager.logout();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return true;
        } else if (id == R.id.action_dashboard) {
            startActivity(new Intent(this, PortalActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
