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

public class TeacherPortalActivity extends AppCompatActivity {

    private GeminiHelper geminiHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        sessionManager = new SessionManager(this);
        String currentRole = sessionManager.getUserRole();
        if (!sessionManager.isLoggedIn() || !(SessionManager.ROLE_TEACHER.equals(currentRole) || SessionManager.ROLE_ADMIN.equals(currentRole))) {
            Toast.makeText(this, "Unauthorized access. Please sign in with valid role.", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return;
        }
        setContentView(R.layout.activity_teacher_portal);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Teacher Portal");
            getSupportActionBar().setSubtitle("Offline sample data • No live school records");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        geminiHelper = new GeminiHelper();

        EditText etQuizTopic = findViewById(R.id.etQuizTopic);
        Button btnGenerateQuizAI = findViewById(R.id.btnGenerateQuizAI);
        ProgressBar pbTeacherAI = findViewById(R.id.pbTeacherAI);
        TextView tvDetails = findViewById(R.id.tvTeacherFeatureDetails);

        Button btnMarkAttendance = findViewById(R.id.btnMarkAttendance);
        Button btnUploadMarks = findViewById(R.id.btnUploadMarks);
        Button btnAssignHomework = findViewById(R.id.btnAssignHomework);
        Button btnSchedule = findViewById(R.id.btnTeacherSchedule);

        // AI Quiz Generator Action
        btnGenerateQuizAI.setOnClickListener(v -> {
            String topic = etQuizTopic.getText().toString().trim();
            if (topic.isEmpty()) {
                Toast.makeText(this, "Please enter a quiz topic first.", Toast.LENGTH_SHORT).show();
                return;
            }

            String prompt = "You are a teacher assistant at KDSS. Create 5 multiple-choice questions (MCQs) with 4 options (A, B, C, D) each and list the correct answers at the end for the topic: " + topic;

            btnGenerateQuizAI.setEnabled(false);
            pbTeacherAI.setVisibility(View.VISIBLE);
            tvDetails.setText("Generating 5 MCQs on \"" + topic + "\"...");

            geminiHelper.askAI(prompt, new GeminiHelper.AIResponseCallback() {
                @Override
                public void onSuccess(String reply) {
                    runOnUiThread(() -> {
                        pbTeacherAI.setVisibility(View.GONE);
                        btnGenerateQuizAI.setEnabled(true);
                        tvDetails.setText("Generated AI Quiz (" + topic + "):\n\n" + reply);
                    });
                }

                @Override
                public void onError(String error) {
                    runOnUiThread(() -> {
                        pbTeacherAI.setVisibility(View.GONE);
                        btnGenerateQuizAI.setEnabled(true);
                        tvDetails.setText("AI Error: " + error);
                    });
                }
            });
        });

        // Standard Teacher Portal Features
        btnMarkAttendance.setOnClickListener(v ->
                tvDetails.setText("Mark Attendance:\n• Class: Grade 10-A\n• Present: 34 / 36 Students\n• Sample attendance preview; not submitted."));

        btnUploadMarks.setOnClickListener(v ->
                tvDetails.setText("Upload Marks:\n• Subject: Computer Science\n• Term: Mid-Term Assessment\n• Status: 36 student entries ready for grading."));

        btnAssignHomework.setOnClickListener(v ->
                tvDetails.setText("Assign Homework:\n• New Task: Chapter 4 Exercises\n• Target Class: Grade 10-A & 10-B\n• Sample homework preview; no notification sent."));

        btnSchedule.setOnClickListener(v ->
                tvDetails.setText("Teacher Lecture Schedule:\n• Period 1: Grade 10-A (CS)\n• Period 3: Grade 11-B (CS)\n• Period 5: Lab Supervision"));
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
